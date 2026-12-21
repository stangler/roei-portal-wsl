-- サンプルデータ（公式発表を確認してから本番データに差し替えること）
INSERT INTO incident (company_name, service_name, announced_on, status, record_count, leaked_data_types, cause_type, actions, source_url, updates, published, created_at, updated_at)
VALUES ('サンプル商事', 'サンプル会員サイト', '2026-12-01', 'POSSIBLE', '約10万件', 'メールアドレス,氏名', '不正アクセス',
        '同じパスワードを使っている他のサイトのパスワードを変える
二段階認証を有効にする
サンプル商事を名乗るメールは、リンクを押さず公式サイトから確認する',
        'https://example.com/notice', '', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
