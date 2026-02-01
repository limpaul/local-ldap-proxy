package org.example;
import com.unboundid.ldap.listener.LDAPListener;
import com.unboundid.ldap.listener.LDAPListenerConfig;
import com.unboundid.ldap.listener.ProxyRequestHandler;
import com.unboundid.ldap.sdk.SingleServerSet;

public class Main {
    public static void main(String[] args) {
        // 1. 실제 LDAP 서버 설정
        String remoteHost = "ds.yessign.or.kr"; // 실제 서버 주소로 수정
        int remotePort = 389;
        int localProxyPort = 1389;

        try {
            // 2. ServerSet의 구현체인 SingleServerSet 생성 (Java 8 호환)
            // [공식 문서 확인 완료]: SingleServerSet은 ServerSet의 하위 클래스입니다.
            SingleServerSet serverSet = new SingleServerSet(remoteHost, remotePort);

            // 3. ProxyRequestHandler 생성 (ServerSet 타입 전달)
            ProxyRequestHandler proxyHandler = new ProxyRequestHandler(serverSet);

            // 4. 리스너 설정 및 시작
            LDAPListenerConfig config = new LDAPListenerConfig(localProxyPort, proxyHandler);
            LDAPListener listener = new LDAPListener(config);

            System.out.println("LDAP Proxy Started: localhost:" + localProxyPort + " -> " + remoteHost + ":" + remotePort);

            // 5. 프록시 실행
            listener.startListening();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
