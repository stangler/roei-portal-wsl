# 漏れたら、まずこれ

企業の情報漏洩を、専門用語なしで一般の人に伝えるサイト。
一覧ではなく「自分はどうすればいいか」まで書く。

## 技術
- Java 21 / Spring Boot 4.2.1
- Spring MVC + Thymeleaf
- Spring Data JPA / Flyway
- ローカルは H2、本番は PostgreSQL（Oracle Cloud Always Free VM 想定）

## 起動（ローカル）
Java 21 が必要。Maven は同梱のラッパーが自動で用意するので、別途インストール不要。

./mvnw spring-boot:run -Dspring-boot.run.profiles=local
.\mvnw.cmd spring-boot.run.profiles=local

ブラウザで http://localhost:8080 を開く。

## テスト・ビルド
./mvnw clean verify

## 運用ルール
- 情報漏洩の根拠は企業の公式発表のみ
- 注意喚起は報道を出典として明記する（公式発表とは書かない）
- 「漏洩確認」と「漏洩のおそれ」を混ぜない
- 漏れた個人情報そのものは載せない・集めない
- 訂正は履歴を残して直す（公開歴のある記事は削除不可）

## できているもの
- 事故の一覧・企業名検索・事故ページ（何が漏れたか／今やること／公式発表・出典・続報・訂正記録・共有）
- 「すべて／情報漏洩／注意喚起」の切り替えと、注意喚起の青系見出し・注記表示
- 初期データ（Flyway db/local/V900__seed.sql でローカル起動時のみ投入）
- 管理画面（ログイン付き。登録・編集・プレビュー・公開／非公開・続報・訂正記録・未公開記事の削除）
- 説明ページ（運営方針・訂正窓口・プライバシー方針）とエラー画面（404 / 5xx）
- 幅360px対応および印刷用CSS

## 次に作るもの
- 訂正窓口のGoogleフォームURL反映
- sitemap.xml / robots.txt の公開URL設定
- 実データを増やす（公式発表を確認した事故から）
- Oracle Cloud Always Free VM へのデプロイ（PostgreSQL）
