-- 初期データ（公式発表に基づく。2026-12-21確認）

-- 1. ゴールドウイン（漏洩）
INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, not_leaked_data_types, cause_type, actions, source_type, source_name, source_url, published, first_published_at, created_at, updated_at, summary, target_people)
VALUES ('ゴールドウイン', 'Goldwin Online Store', '2026-12-07', 'LEAK', 'POSSIBLE', '最大7,443,198件（データ件数）',
        '氏名,住所,電話番号,メールアドレス,生年月日,性別,会員ID,ログインID,ハッシュ化されたパスワード,注文日時,注文金額,一部のお客さまのクレジットカード番号下4桁',
        NULL,
        'ECシステムと外部システムとのデータ連携システムへの不正アクセス',
        'Goldwin Online Storeと同じパスワードを使っている他のサイトのパスワードを変える
ゴールドウインを名乗るメールや電話でカード番号やパスワードを聞かれても答えない
身に覚えのない注文やカード利用がないか明細を見る',
        'OFFICIAL', NULL,
        'https://about.goldwin.co.jp/news/page-41201',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        'ECサイトに不正アクセス、最大744万件の個人情報が流出のおそれ',
        'Goldwin Online Storeを利用した人、同じパスワードを他で使っている人');

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = 'ゴールドウイン' AND service_name = 'Goldwin Online Store'), '2026-12-16', '第三報で最大件数が判明', 'OFFICIAL', 'https://about.goldwin.co.jp/news/page-41201', CURRENT_TIMESTAMP);

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = 'ゴールドウイン' AND service_name = 'Goldwin Online Store'), '2026-12-17', '停止していたサービスを再開', 'OFFICIAL', 'https://about.goldwin.co.jp/news/page-41201', CURRENT_TIMESTAMP);

-- 2. ヨドバシカメラ（漏洩）
INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, not_leaked_data_types, cause_type, actions, source_type, source_name, source_url, published, first_published_at, created_at, updated_at, summary, target_people)
VALUES ('ヨドバシカメラ', NULL, '2026-12-14', 'LEAK', 'CONFIRMED', 'メールアドレス10,432,119件',
        'メールアドレスのみ',
        '氏名・住所・電話番号、パスワード、クレジットカード情報の流出はないと公表',
        '外部サービスとの連携システムへの不正アクセス（2026-11-18〜12-06）',
        'ヨドバシを名乗るメールはリンクを押さず、公式サイトや公式アプリから確認する
心当たりのないメールのリンクや添付ファイルを開かず、メールごと削除する
パスワードは漏れていないので慌てて変える必要はない。ただし使い回しはこの機会に見直す',
        'OFFICIAL', NULL,
        'https://global.yodobashi/announcement/2382/',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        'メールアドレス約1,043万件が流出、氏名やパスワードは影響なし',
        'ヨドバシカメラのメール会員、心当たりのないメールを受け取る人');

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = 'ヨドバシカメラ' AND service_name IS NULL), '2026-12-14', '対象者への個別案内を開始', 'OFFICIAL', 'https://global.yodobashi/announcement/2382/', CURRENT_TIMESTAMP);

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = 'ヨドバシカメラ' AND service_name IS NULL), '2026-12-19', '対象者全員へのメール配信完了', 'OFFICIAL', 'https://global.yodobashi/announcement/2382/', CURRENT_TIMESTAMP);

-- 3. PPIH majica（漏洩）
INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, not_leaked_data_types, cause_type, actions, source_type, source_name, source_url, published, first_published_at, created_at, updated_at, summary, target_people)
VALUES ('PPIH', '電子マネー majica', '2026-12-18', 'LEAK', 'CONFIRMED', '顧客748,515件（問い合わせ記録）',
        '電話番号,氏名,majica番号,メールアドレス,住所,生年月日,一部にクレジットカード番号547件,銀行口座番号582件,パスポート番号169件,VISAプリペイド番号1,212件',
        NULL,
        'サーバーの脆弱性を突かれ、複数のシステムに不正アクセス（2026-12-16検知）',
        '身に覚えのない電話・SMS・メールに個人情報を伝えず、不審なリンクを開かない
カードや口座の明細に身に覚えのない利用がないか見る
対象者には会社から個別に連絡が来る。来たら公式の問い合わせ先で本物か確認する',
        'OFFICIAL', NULL,
        'https://ppih.co.jp/pdf/20261218_release.pdf',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        'majica会員約75万人の個人情報が流出、一部にカード番号も',
        'majica会員、カードや口座を利用している人');

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = 'PPIH' AND service_name = '電子マネー majica'), '2026-12-18', '15時時点で二次被害の報告は確認されていない', 'OFFICIAL', 'https://ppih.co.jp/pdf/20261218_release.pdf', CURRENT_TIMESTAMP);

-- 4. 三井住友銀行（注意喚起）
INSERT INTO incident (company_name, service_name, announced_on, category, status, record_count, leaked_data_types, not_leaked_data_types, cause_type, actions, source_type, source_name, source_url, published, first_published_at, created_at, updated_at, summary, target_people)
VALUES ('三井住友銀行', '三井住友銀行アプリ', '2026-12-21', 'ALERT', NULL, NULL,
        NULL,
        NULL,
        '情報漏洩の公表ではない。アプリの更新を促す表示を操作した利用者が不正出金被害に遭ったとの報道',
        'アプリの更新は画面の表示からではなく、App StoreやGoogle Playから行う
スマホやパソコンのOSを最新の状態にする
身に覚えのない出金があったら、すぐ銀行に連絡する',
        'REPORT', 'ITmedia',
        'https://www.itmedia.co.jp/news/article/2612/21/2000004227/',
        TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        'アプリ更新を促す偽表示に注意、三井住友銀行を名乗る不正出金被害',
        '三井住友銀行アプリ利用者、スマホを使う人');

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = '三井住友銀行' AND service_name = '三井住友銀行アプリ'), '2026-12-19', '神戸新聞が不正出金被害を報道', 'REPORT', 'https://www.itmedia.co.jp/news/article/2612/21/2000004227/', CURRENT_TIMESTAMP);

INSERT INTO incident_update (incident_id, happened_on, content, source_type, source_url, created_at)
VALUES ((SELECT id FROM incident WHERE company_name = '三井住友銀行' AND service_name = '三井住友銀行アプリ'), '2026-12-21', '銀行がITmediaの取材に、アプリ不具合修正とは無関係と説明', 'REPORT', 'https://www.itmedia.co.jp/news/article/2612/21/2000004227/', CURRENT_TIMESTAMP);
