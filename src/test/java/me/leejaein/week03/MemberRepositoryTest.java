package me.leejaein.week03;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Sql("/insert-members.sql")
class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;


    /* 조회 메서드 */
    /*
    // 전체 조회: findAll() 메서드 사용
    @Test
    void getAllMembers() {
        // when
        List<Member> members = memberRepository.findAll();

        // then
        assertThat(members.size()).isEqualTo(3);
    }

    // 아이디로 조회: findById() 메서드 사용
    @Test
    void getMemberById() {
        // when
        Member member = memberRepository.findById(2L).get();

        // then
        assertThat(member.getName()).isEqualTo("B");
    }

    // 특정 컬럼으로 조회: 쿼리 메서드 명명 규칙에 맞게 정의 후 사용
    @Test
    void getMemberByName() {
        // when
        Member member = memberRepository.findByName("C").get();

        // then
        assertThat(member.getId()).isEqualTo(3);
    }
    */


    /* 추가/삭제 메서드 */
    /*
    // 멤버 A 추가
    @Test
    void saveMembers() {
        // given
        Member member = new Member("A");

        // when
        memberRepository.save(member);

        // then
        assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("A");
    }
    */

    /*
    // 추가 멤버 한꺼번에 추가
    @Test
    void saveMembers() {
        // given
        List<Member> members = List.of(new Member(("B")), new Member("C"));

        // when
        memberRepository.flush();
        memberRepository.saveAll(members);

        // then
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }
    */

    @Test
    void deleteMemberById() {
        // when
        memberRepository.deleteById(2L);

        // then
        assertThat(memberRepository.findById(2L).isEmpty()).isTrue();
    }

    /*
    // 모든 데이터 삭제
    void deleteAll() {
        // when
        memberRepository.deleteAll();

        // then
        assertThat(memberRepository.findAll().size()).isZero();
    }

    @AfterEach
    public void cleanUp() {
        memberRepository.deleteAll();
    }
     */


    /* 수정 메서드 */
    @Test
    void update() {
        // given
        Member member = memberRepository.findById(2L).get();

        // when
        member.changeName("BC");

        // then
        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("BC");
    }
}