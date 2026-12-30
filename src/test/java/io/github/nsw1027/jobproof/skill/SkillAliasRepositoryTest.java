package io.github.nsw1027.jobproof.skill;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest                                //JPA 테스트 모드(끝나면 자동 롤백)

public class SkillAliasRepositoryTest {

    @Autowired                                  // JPA가 관리하는 객체 상자(1차 캐시)를 직접 다루려고
    EntityManager entityManager;

    @Autowired                              //별칭이 가리킬 기술을 먼저 저장하려고 씀
    SkillRepository skillRepository;

    @Autowired                              //이번에 테스트할 Repository
    SkillAliasRepository skillAliasRepository;

    @Test
    @DisplayName("별칭으로 찾으면 연결된 기술이 나온다")
    void findByAlias() {

        //given: 기술 "Java"를 저장하고, 그 기술을 가리키는 별칭 "자바" 저장
        Skill java = skillRepository.save(new Skill("Java"));   //저장한 기술을 받아 둠
        skillAliasRepository.save(new SkillAlias("자바", java));

        // 저장한 객체를 재사용하지 않고 DB에서 다시 조회하기 위해 초기화
        entityManager.flush();   //아직 DB에 안 보낸 변경이 있으면 먼저 반영
        entityManager.clear();   //1차 캐시를 비움 → 아래 findByAlias가 DB에서 다시 읽음

        //when: 별칭 "자바"로 찾기
        Optional<SkillAlias> result = skillAliasRepository.findByAlias("자바");

        //then: 별칭이 가리키는 기술의 이름이 "Java"여야 함
        assertThat(result).isPresent();
        assertThat(result.get().getSkill().getName()).isEqualTo("Java");
    }

    @Test
    @DisplayName("같은 별칭으로 두 번 저장하면 예외가 난다")
    void duplicateAlias() {

        //given: 기술 저장 + 첫 번째 별칭 저장(saveAndFlush로 바로 DB에 반영)
        Skill java = skillRepository.save(new Skill("Java"));
        skillAliasRepository.saveAndFlush(new SkillAlias("자바", java));

        //when & then: 같은 별칭으로 또 저장하면 예외가 나야 함(alias의 UNIQUE 덕분)
        assertThatThrownBy(() -> skillAliasRepository.saveAndFlush(new SkillAlias("자바", java)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("서로 다른 기술에 같은 별칭을 등록하면 예외가 난다")
    void duplicateAliasWithDifferentSkill() {

        //given: 기술 2개 저장, "자바"는 Java에 먼저 연결
        Skill java = skillRepository.save(new Skill("Java"));
        Skill javaScript = skillRepository.save(new Skill("JavaScript"));
        skillAliasRepository.saveAndFlush(new SkillAlias("자바", java));

        //when & then: 같은 "자바"를 JavaScript에 연결하려고 하면 막혀야 함
        assertThatThrownBy(() -> skillAliasRepository.saveAndFlush(new SkillAlias("자바", javaScript)))
                .isInstanceOf(DataIntegrityViolationException.class);

    }
}
