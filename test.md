下面是每个接口的 **`curl`** 测试语句，帮助你测试整个 `UserController` 的 CRUD 操作。每个请求都对应一个 HTTP 方法，支持的操作包括获取所有用户、通过 ID 获取用户、创建、更新和删除用户等。

### 1. 获取所有用户 (`GET /users`)

```bash
curl -X GET http://localhost:8080/users
```

* **说明**：返回所有用户的信息。

### 2. 根据 ID 获取用户 (`GET /users/{id}`)

```bash
curl -X GET http://localhost:8080/users/1
```

* **说明**：返回 ID 为 `1` 的用户信息。

### 3. 根据 Email 获取用户 (`GET /users/email/{email}`)

```bash
curl -X GET http://localhost:8080/users/email/user1@lab.com
```

* **说明**：根据用户的 `email` 查找用户，返回 `user1@lab.com` 的用户信息。

### 4. 根据 Username 获取用户 (`GET /users/username/{username}`)

```bash
curl -X GET http://localhost:8080/users/username/user1
```

* **说明**：根据用户的 `username` 查找用户，返回 `user1` 的用户信息。

### 5. 创建新用户 (`POST /users`)

```bash
curl -X POST http://localhost:8080/users \
    -H "Content-Type: application/json" \
    -d '{
        "username": "newUser",
        "password": "password123",
        "email": "newuser@lab.com",
        "phone": "12345678901",
        "status": "active"
    }'
```

* **说明**：创建一个新的用户，传递用户的 `username`、`password`、`email`、`phone` 和 `status`。

### 6. 更新用户 (`PUT /users/{id}`)

```bash
curl -X PUT http://localhost:8080/users/1 \
    -H "Content-Type: application/json" \
    -d '{
        "username": "updatedUser",
        "password": "newPassword123",
        "email": "updateduser@lab.com",
        "phone": "98765432100",
        "status": "inactive"
    }'
```

* **说明**：更新 ID 为 `1` 的用户信息。传递更新后的 `username`、`password`、`email`、`phone` 和 `status`。

### 7. 删除用户 (`DELETE /users/{id}`)

```bash
curl -X DELETE http://localhost:8080/users/1
```

* **说明**：删除 ID 为 `1` 的用户。

### 8. 根据 Email 获取用户 (`GET /users/email/{email}`) 示例

```bash
curl -X GET http://localhost:8080/users/email/admin@example.com
```

* **说明**：根据 `email` 查找用户（这里查询的是 `admin@example.com`）。

---

### 总结：

* `GET /users`: 获取所有用户信息
* `GET /users/{id}`: 根据用户 ID 获取用户信息
* `GET /users/email/{email}`: 根据用户 Email 获取用户信息
* `GET /users/username/{username}`: 根据用户名获取用户信息
* `POST /users`: 创建一个新用户
* `PUT /users/{id}`: 更新指定 ID 用户的信息
* `DELETE /users/{id}`: 删除指定 ID 的用户

这些 `curl` 命令可以帮助你快速测试 API。只需替换适当的参数（如 ID、email 或 username），就可以模拟对每个接口的调用。
