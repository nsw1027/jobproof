package io.github.nsw1027.jobproof.skill;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest                                // JPA 테스트 모드 (끝나면 데이터 자동 롤백)
public class SkillRepositoryTest {
    @Autowired                               // Spring이 만든 Repository 가져오기
    SkillRepository skillRepository;

    @Test
    @DisplayName("기술을 저장하고 이름으로 찾을 수 있다")
    void saveAndFindByName() {

        //given: 기술 1개 준비
        Skill skill = new Skill("Java");

        //when: 저장하고 이름으로 찾기
        skillRepository.save(skill);
        Optional<Skill> result = skillRepository.findByName("Java");     // 방금 저장한 "Java"로 찾기

        //then: 찾은 기술의 이름이 "Java"여야 함
        assertThat(result).isPresent();                                   // 상자가 비어 있지 않아야 함
        assertThat(result.get().getName()).isEqualTo("Java");   // 상자 안 기술의 이름 확인
    }

    @Test
    @DisplayName("없는 이름으로 찾으면 빈 Optional을 반환한다")
    void findByNameNotFound() {
        //given: 그 어떤 기술도 저장하지 않음

        //when: 저장하지 않은 이름으로 찾기
        Optional<Skill> result = skillRepository.findByName("Python");

        //then: 상자가 비어 있어야 한다
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("같은 이름으로 두번 저장하면 예외가 난다")
    void duplicateName() {

        //given: 첫 번째 기술 저장 (saveAndFlush로 바로 DB에 반영)
        skillRepository.saveAndFlush(new Skill("Java"));

        //when & then: 같은 이름으로 또 저장하면 예외가 나야 함 (name의 UNIQUE 덕분)
        assertThatThrownBy(() -> skillRepository.saveAndFlush(new Skill("Java")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
