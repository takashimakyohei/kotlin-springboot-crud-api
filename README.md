# Spring Boot + MySQL (Docker) 開発環境構築手順

## 前提条件
- Docker, Docker Compose がインストールされていること

## セットアップ手順

### 1. リポジトリをクローン
```
git clone <このリポジトリのURL>
cd kotlin-springboot-crud-api
```

### 2. Dockerコンテナのビルド＆起動
```
docker-compose up --build
```

### 3. APIテスト例

#### Book登録（POST）
```
curl -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"title":"テスト本","author":"著者名","price":1234}'
```

#### Book更新（PUT）
```
curl -X PUT http://localhost:8080/books/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"新タイトル","author":"新著者","price":2000}'
```

#### Book削除（DELETE）
```
curl -X DELETE http://localhost:8080/books/1
```

## 補足
- start.shでホットリロード用の起動をしています。
