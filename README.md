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
- 情報漏洩の根拠は企業の公式発表のみ
- 注意喚起は報道を出典として明記する（公式発表とは書かない）
- 「漏洩確認」と「漏洩のおそれ」を混ぜない
- 漏れた個人情報そのものは載せない・集めない
- 訂正は履歴を残して直す

## できているもの
- 事故の一覧・企業名検索・事故ページ（何が漏れたか／今やること／公式発表）
- 「すべて／情報漏洩／注意喚起」の切り替え
- 初期データ4件（情報漏洩3件、注意喚起1件。`data.sql` で起動のたびに入る）
- 管理画面（ログイン付き。事故の登録・編集・削除、公開／非公開の切り替え）

## 次に作るもの
- 実データを増やす（公式発表を確認した事故から）
- 用語集
- 企業登録と通知メール
- Oracle Cloud Always Free VM へのデプロイ（PostgreSQL）
