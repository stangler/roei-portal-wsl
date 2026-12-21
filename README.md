# 漏れたら、まずこれ

企業の情報漏洩を、専門用語なしで一般の人に伝えるサイト。
一覧ではなく「自分はどうすればいいか」まで書く。

## 技術
- Java 21 / Spring Boot 3.4
- Spring MVC + Thymeleaf
- Spring Data JPA
- ローカルは H2、本番は PostgreSQL（Oracle Cloud Always Free VM 想定）

## 起動（ローカル）
Java 21 が必要。Maven は同梱のラッパーが自動で用意するので、別途インストール不要。

```bash
./mvnw spring-boot:run        # Linux / WSL / Mac
.\mvnw.cmd spring-boot:run    # Windows PowerShell
```

（Maven をインストール済みなら `mvn spring-boot:run` でもよい）

ブラウザで http://localhost:8080 を開く。

## 運用ルール
- 根拠は企業の公式発表のみ
- 「漏洩確認」と「漏洩のおそれ」を混ぜない
- 漏れた個人情報そのものは載せない・集めない
- 訂正は履歴を残して直す

## 次に作るもの
- 管理画面（事故の登録・編集、続報追加）
- 用語集
- 企業登録と通知メール
