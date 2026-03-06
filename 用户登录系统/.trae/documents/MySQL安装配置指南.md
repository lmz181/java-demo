# MySQL 8.0 安装配置指南

## 一、下载MySQL

1. **访问MySQL官方下载页面**：
   - 地址：https://dev.mysql.com/downloads/mysql/

2. **选择版本**：
   - 版本：8.0.45（或最新的8.0版本）
   - 操作系统：Windows (x86, 64-bit)

3. **下载ZIP Archive版本**：
   - 文件名称：mysql-8.0.45-winx64.zip
   - 大小：约233.6M

## 二、安装MySQL

1. **解压文件**：
   - 将下载的zip文件解压到 `D:\MySQL8.0` 目录
   - 解压后应该得到 `D:\MySQL8.0\mysql-8.0.45-winx64` 目录

2. **创建配置文件**：
   - 在 `D:\MySQL8.0\mysql-8.0.45-winx64` 目录下创建 `my.ini` 文件
   - 内容如下：

```ini
[mysqld]
# 设置3306端口
port=3306
# 设置mysql的安装目录
basedir=D:\MySQL8.0\mysql-8.0.45-winx64
# 设置mysql数据库的数据的存放目录
datadir=D:\MySQL8.0\mysql-8.0.45-winx64\data
# 允许最大连接数
max_connections=200
# 允许连接失败的次数。这是为了防止有人从该主机试图攻击数据库系统
max_connect_errors=10
# 服务端使用的字符集默认为UTF8
character-set-server=utf8mb4
# 创建新表时将使用的默认存储引擎
default-storage-engine=INNODB
# 默认使用"mysql_native_password"插件认证
default_authentication_plugin=mysql_native_password

[mysql]
# 设置mysql客户端默认字符集
default-character-set=utf8mb4

[client]
# 设置mysql客户端连接服务端时默认使用的端口
port=3306
default-character-set=utf8mb4
```

3. **初始化MySQL**：
   - 以管理员身份打开命令提示符
   - 执行以下命令：

```cmd
cd D:\MySQL8.0\mysql-8.0.45-winx64\bin
mysqld --initialize --console
```

   - 执行完成后，会输出root用户的初始密码，例如：
   ```
   A temporary password is generated for root@localhost: ************
   ```
   - 请记录这个初始密码，后续登录需要使用

4. **安装MySQL服务**：
   - 执行以下命令：

```cmd
mysqld --install MySQL80
```

5. **启动MySQL服务**：
   - 执行以下命令：

```cmd
net start MySQL80
```

6. **修改root密码**：
   - 执行以下命令登录MySQL：

```cmd
mysql -u root -p
```
   - 输入之前记录的初始密码
   - 登录成功后，执行以下命令修改密码：

```sql
ALTER USER 'root'@'localhost' IDENTIFIED BY '123456';
```

7. **创建数据库**：
   - 执行以下命令创建userdb数据库：

```sql
CREATE DATABASE userdb;
EXIT;
```

## 三、配置环境变量

1. **添加MySQL到Path**：
   - 右键点击“此电脑” → “属性” → “高级系统设置” → “环境变量”
   - 在“系统变量”的 `Path` 中添加：`D:\MySQL8.0\mysql-8.0.45-winx64\bin`

## 四、启动项目

1. **启动后端**：
   - 打开命令提示符
   - 执行以下命令：

```cmd
cd d:\DevCode\TraeProjects
mvn spring-boot:run
```

2. **启动前端**：
   - 打开新的命令提示符
   - 执行以下命令：

```cmd
cd d:\DevCode\TraeProjects\frontend
npm run serve
```

3. **访问应用**：
   - 前端地址：http://localhost:8080
   - 后端API地址：http://localhost:9090/api/users

## 五、常见问题排查

1. **MySQL服务启动失败**：
   - 检查 `my.ini` 配置文件是否正确
   - 检查 `data` 目录是否存在且权限正确
   - 检查端口3306是否被占用

2. **无法连接到MySQL**：
   - 确认MySQL服务已启动
   - 确认用户名和密码正确
   - 确认数据库 `userdb` 已创建

3. **项目启动失败**：
   - 检查MySQL连接配置是否正确
   - 检查Java和Maven环境是否正常
   - 查看错误日志获取详细信息

## 六、验证命令

安装完成后，可以执行以下命令验证MySQL是否正常工作：

```cmd
# 验证MySQL服务状态
net start MySQL80

# 验证MySQL连接
mysql -u root -p123456 -e "SELECT version();"

# 验证数据库是否存在
mysql -u root -p123456 -e "SHOW DATABASES;"
```

如果以上步骤都执行成功，项目应该能够正常启动和运行。