# 테이블 설계

## 전체 구조

```
member ─┬─< experience ─< experience_skill >─┐
        │                                    ├─ skill ─< skill_alias
        └─< job_posting ─< posting_skill  >──┘
```

- `─<` : 하나가 여러 개를 가진다 (회원 한 명이 경험 여러 개)
- 경험과 기술, 공고와 기술은 다대다라서 중간에 연결 테이블을 둔다

## member (회원)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 회원 번호 | 숫자 | X | PK |
| email | 로그인 아이디로 쓰는 이메일 | 글자 | X | UNIQUE |
| password | 암호화된 비밀번호 (BCrypt) | 글자 | X | |
| name | 회원 이름 (화면 표시용) | 글자 | X | |
| created_at | 가입 일시 | 날짜+시간 | X | |

## experience (내 경험)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 경험 번호 | 숫자 | X | PK |
| member_id | 경험을 등록한 회원 | 숫자 | X | FK → member.id |
| type | 경험 종류 (EDUCATION / CAREER / PART_TIME / CERTIFICATE / PROJECT) | 글자 | X | 정해진 값만 |
| title | 경험 이름 (과정명, 자격증명, 프로젝트명 등) | 글자 | X | |
| organization | 기관명 (학교, 학원, 회사, 자격증 발급처) | 글자 | O | |
| start_date | 시작일 (자격증은 비워 둠) | 날짜 | O | |
| end_date | 종료일 (자격증은 취득일, 진행 중이면 비워 둠) | 날짜 | O | |
| description | 상세 내용 (배운 것, 한 일, 성과) | 긴 글 | O | |

## skill (기술 표준 이름)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 기술 번호 | 숫자 | X | PK |
| name | 기술 이름 (Java, Spring, MySQL …) | 글자 | X | UNIQUE |

## skill_alias (기술의 다른 이름)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 별칭 번호 | 숫자 | X | PK |
| alias | 공고에 나오는 다른 이름 (스프링, 자바 …) | 글자 | X | UNIQUE |
| skill_id | 가리키는 기술 | 숫자 | X | FK → skill.id |

## experience_skill (경험 ↔ 기술)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 연결 번호 | 숫자 | X | PK |
| experience_id | 어떤 경험인지 | 숫자 | X | FK → experience.id |
| skill_id | 어떤 기술인지 | 숫자 | X | FK → skill.id |

- (experience_id, skill_id) 묶어서 UNIQUE

## job_posting (저장한 채용공고)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 공고 번호 | 숫자 | X | PK |
| member_id | 공고를 저장한 회원 | 숫자 | X | FK → member.id |
| company | 회사명 | 글자 | X | |
| title | 공고 제목 (모집 분야) | 글자 | X | |
| content | 공고 본문 원문 | 긴 글 | X | |
| created_at | 저장 일시 | 날짜+시간 | X | |

## posting_skill (공고 ↔ 기술)

| 컬럼 | 설명 | 타입 | NULL | 규칙 |
|---|---|---|---|---|
| id | 연결 번호 | 숫자 | X | PK |
| job_posting_id | 어떤 공고인지 | 숫자 | X | FK → job_posting.id |
| skill_id | 어떤 기술인지 | 숫자 | X | FK → skill.id |

- (job_posting_id, skill_id) 묶어서 UNIQUE

## 설계하면서 정한 것

- **기술 이름과 별칭을 나눴다.** 공고마다 "스프링", "Spring Boot"처럼 다르게 써서 하나로 모아야 비교가 된다. 새 표현이 나오면 코드 수정 없이 별칭만 추가하면 된다.
- **다른 테이블은 이름이 아니라 번호(id)로 가리킨다.** 기술 이름이 바뀌어도 연결이 끊기지 않는다.
- **중복은 DB의 UNIQUE로 막는다.** 코드에서만 검사하면 동시에 요청이 들어올 때 둘 다 통과할 수 있다.
- - **아르바이트는 경력(CAREER)과 나눴다.** 신입 이력서에서는 알바를 경력 칸이 아니라 기타 경험으로 따로 쓰는 경우가 많아서, 양식에 맞춰 꺼내 쓸 수 있게 했다.
- **자격증 취득일은 end_date에 넣는다.** end_date가 비어 있으면 "진행 중"이라는 뜻으로 쓰기 때문에, start_date에 넣으면 자격증이 진행 중처럼 보인다.
- **공고 원문을 저장한다.** 기술 사전에 새 단어가 추가되면 원문으로 다시 추출할 수 있다.
- **비교 결과는 저장하지 않는다.** 경험이나 공고가 바뀌면 결과도 달라지므로 조회할 때마다 계산한다.
- **비밀번호는 BCrypt로 암호화해서 저장한다.**
