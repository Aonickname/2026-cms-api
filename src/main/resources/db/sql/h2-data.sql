-- [공지사항]
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('[공지] 맑은 기술 CMS 서비스 점검 안내', '시스템 안정화를 위한 정기 점검이 예정되어 있습니다. 일시: 2026-03-20 02:00 ~ 04:00', 45, 'admin@malgn.com');

-- [기술 블로그 스타일]
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('Spring Boot 4에서 Virtual Thread 활용하기', '자바 25와 스프링 부트 4 환경에서 가상 스레드를 활용하여 성능을 최적화하는 방법을 공유합니다.', 120, 'sebin@example.com');

INSERT INTO contents (title, description, view_count, create_by)
VALUES ('JPA Auditing으로 생성/수정 시간 자동화하기', 'BaseEntity를 상속받아 중복 코드를 줄이고 데이터를 투명하게 관리하는 노하우를 소개합니다.', 88, 'sebin@example.com');

-- [기능 안내]
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('신규 기능: 마크다운 에디터 지원 안내', '이제 CMS 본문 작성 시 마크다운 문법을 사용하여 더 풍성한 콘텐츠를 제작할 수 있습니다.', 32, 'admin@malgn.com');

-- [페이징 테스트용 데이터들]
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('REST API 설계 시 주의해야 할 5가지 원칙', 'HTTP 메서드의 올바른 사용과 상태 코드 설계에 대해 알아봅니다.', 56, 'sebin@example.com');

INSERT INTO contents (title, description, view_count, create_by)
VALUES ('팀 빌딩: 2026 상반기 워크샵 후기', '지난주 진행된 팀 빌딩 워크샵의 즐거운 현장 사진과 소감을 공유합니다.', 92, 'admin@malgn.com');

INSERT INTO contents (title, description, view_count, create_by)
VALUES ('데이터베이스 인덱스 최적화 전략', '대용량 데이터 조회 시 성능을 획기적으로 개선할 수 있는 인덱스 설계 기법입니다.', 41, 'sebin@example.com');

INSERT INTO contents (title, description, view_count, create_by)
----- (페이징 확인을 위해 제목만 다르게 반복) -----
VALUES ('효율적인 협업을 위한 Git 브랜치 전략', 'Git Flow와 GitHub Flow의 차이점을 비교해보고 우리 팀에 맞는 전략을 찾아봅니다.', 15, 'sebin@example.com');
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('2026년 백엔드 개발 트렌드 전망', '클라우드 네이티브 환경과 AI 기반 코드 어시스턴트의 발전에 따른 변화를 짚어봅니다.', 77, 'sebin@example.com');
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('보안 가이드: CSRF 공격 방어하기', 'Spring Security를 사용하여 웹 취약점으로부터 서비스를 보호하는 방법을 설명합니다.', 23, 'admin@malgn.com');
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('사내 도서관 신규 도서 입고 안내', '개발 관련 신간 도서 20권이 입고되었습니다. 많은 이용 부탁드립니다.', 10, 'admin@malgn.com');
INSERT INTO contents (title, description, view_count, create_by)
VALUES ('테스트 코드 작성의 중요성', '견고한 서비스를 만들기 위한 JUnit5 기반 단위 테스트 작성 가이드입니다.', 64, 'user@malgn.com');

-- 각 역할 별 계정 1개 씩 기본 생성, 회원가입 시 id 3번부터 추가 계정 생성
INSERT INTO users (id, email, password, role)
VALUES ('1', 'admin@malgn.com', '$2a$10$tfCJXXHYyIz33ZSNq3yaGuAGd8HBYa2y7bdH.WhVxJwlaJwRRxJ8K', 'ROLE_ADMIN');
INSERT INTO users (id, email, password, role)
VALUES ('2', 'user@malgn.com', '$2a$10$tfCJXXHYyIz33ZSNq3yaGuAGd8HBYa2y7bdH.WhVxJwlaJwRRxJ8K', 'ROLE_USER');

ALTER TABLE users ALTER COLUMN id RESTART WITH 3;
