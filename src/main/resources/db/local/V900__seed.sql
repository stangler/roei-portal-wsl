-- 初期データ（公式発表に基づく。2026-12-21確認）
INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, cause_type, actions, source_url, updates, published, created_at, updated_at)
VALUES ('ゴールドウイン', 'Goldwin Online Store', '2026-12-07', 'LEAK', 'POSSIBLE', '最大7,443,198件（データ件数）',
        '氏名,住所,電話番号,メールアドレス,生年月日,性別,会員ID,ログインID,ハッシュ化されたパスワード,注文日時,注文金額,一部のお客さまのクレジットカード番号下4桁',
        'ECシステムと外部システムとのデータ連携システムへの不正アクセス',
        'Goldwin Online Storeと同じパスワードを使っている他のサイトのパスワードを変える
ゴールドウインを名乗るメールや電話でカード番号やパスワードを聞かれても答えない
身に覚えのない注文やカード利用がないか明細を見る',
        'https://about.goldwin.co.jp/news/page-41201',
        '2026-12-16 第三報で最大件数が判明
2026-12-17 停止していたサービスを再開',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, cause_type, actions, source_url, updates, published, created_at, updated_at)
VALUES ('ヨドバシカメラ', NULL, '2026-12-14', 'LEAK', 'CONFIRMED', 'メールアドレス10,432,119件',
        'メールアドレスのみ（氏名・住所・電話番号、パスワード、クレジットカード情報の流出はないと公表）',
        '外部サービスとの連携システムへの不正アクセス（2026-11-18〜12-06）',
        'ヨドバシを名乗るメールはリンクを押さず、公式サイトや公式アプリから確認する
心当たりのないメールのリンクや添付ファイルを開かず、メールごと削除する
パスワードは漏れていないので慌てて変える必要はない。ただし使い回しはこの機会に見直す',
        'https://global.yodobashi/announcement/2382/',
        '2026-12-14 対象者への個別案内を開始
2026-12-19 対象者全員へのメール配信完了',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, cause_type, actions, source_url, updates, published, created_at, updated_at)
VALUES ('PPIH', '電子マネー majica', '2026-12-18', 'LEAK', 'CONFIRMED', '顧客748,515件（問い合わせ記録）',
        '電話番号,氏名,majica番号,メールアドレス,住所,生年月日,一部にクレジットカード番号547件,銀行口座番号582件,パスポート番号169件,VISAプリペイド番号1,212件',
        'サーバーの脆弱性を突かれ、複数のシステムに不正アクセス（2026-12-16検知）',
        '身に覚えのない電話・SMS・メールに個人情報を伝えず、不審なリンクを開かない
カードや口座の明細に身に覚えのない利用がないか見る
対象者には会社から個別に連絡が来る。来たら公式の問い合わせ先で本物か確認する',
        'https://ppih.co.jp/pdf/20261218_release.pdf',
        '2026-12-18 15時時点で二次被害の報告は確認されていない',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, cause_type, actions, source_url, updates, published, created_at, updated_at)
VALUES ('三井住友銀行', '三井住友銀行アプリ', '2026-12-21', 'ALERT', 'INVESTIGATING', NULL,
        '情報漏洩の公表ではない。アプリの更新を促す表示を操作した利用者が不正出金被害に遭ったとの報道',
        '原因は調査中。銀行はアプリの不具合修正やOS更新の呼びかけとは無関係と説明',
        'アプリの更新は画面の表示からではなく、App StoreやGoogle Playから行う
スマホやパソコンのOSを最新の状態にする
身に覚えのない出金があったら、すぐ銀行に連絡する',
        'https://www.itmedia.co.jp/news/article/2612/21/2000004227/',
        '2026-12-19 神戸新聞が不正出金被害を報道
2026-12-21 銀行がITmediaの取材に、アプリ不具合修正とは無関係と説明',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
