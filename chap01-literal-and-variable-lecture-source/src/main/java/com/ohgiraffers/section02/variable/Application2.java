package com.ohgiraffers.section02.variable;

public class Application2 {
    public static void main(String[] args) {
        /* 변수 명명 규칙 확인*/
        // 1-1. 동일한 범위({}, 블럭) 내에서는 동일한 변수명 사용 불가
        int age; //int age;

        // 1-2. 예약어 사용 불가
        //int true; int int;

        // 1-3. 대소문자 구분
        int inum;
        int Inum;

        // 1-4. 변수명은 숫자로 시작할 수 없다
        //int 1age;
        int age1;
        int age1age;

        // 1-5. 특수 기호는 _(언더스코어) / $(달러)만 사용 가능
        int _age;
        int $age;
        int a_age$;
        //int ^age;
        //int *age;

        /* java & 개발자들의 약속(규약) */
        // 2-1. 변수명의 길이 제한은 없다.
        int wertyuioppasghfjxczvvmwrvefvertgaergfDFSCDCFGAEGRGDFSD;

        // 2-2. 여러 단어의 합성어는 Camel-Case 형식으로 작성
        // - 모든 단어를 붙혀 쓰되, 연결되는 단어의 첫 글자를 대문자로 표현
        int maxAge = 10;
        int showMeTheMoney;
        String myNameIsJungMyungkeun = "정명근";

        // 2-3. 단어와 단어 사이를 연결할 때 _를 사용하지 않음
        // Snake-Case
        // 다른 언어 또는 DB와 연결 시 모호함을 발생 시킬 수 있음

        // 2-4. 한글로 변수명 설정 권장 안함

        // 2-5. 변수명은 저장된 값이 어떤 의미를 가지는지 알 수 있게 작명
        String s;					    //변수가 어떤 의미인지 파악하기 힘들다.
        String name;				    //문자열 형태의 이름이 저장되겠구나 하는 의도가 파악이 된다.

        /* 2-6. 전형적인 변수 이름이 있다면 가급적 사용하도록 한다. */
        int sum = 0;
        int max = 10;
        int min = 0;
        int count = 1;

        /* 2-7. 명사형으로 작성할 수 있도록 한다. */
        String goHome;				    //가능하긴 하지만 가급적 명사형으로 짓는다.
        String home;

        /* 2-8. boolean 형은 의문문으로 가급적 긍정형태로 네이밍한다. */
        boolean isAlive = true;
        boolean isDead = false;	//부정형보다는 긍정형이 더 나은 방식이다.


    }
}
