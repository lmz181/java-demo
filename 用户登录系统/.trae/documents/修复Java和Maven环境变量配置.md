## 问题分析

通过检查系统环境变量和实际目录结构，我发现了以下问题：

1. **Java JDK**：
   - 环境变量配置：`D:\Java jdk\jdk21\bin`
   - 实际安装路径：`D:\RuntimeEnvs\Java\Java jdk\jdk21\bin`

2. **Maven**：
   - 环境变量配置：`D:\DEV\apache-maven-3.9.12\bin`
   - 实际安装路径：`D:\RuntimeEnvs\Java\apache-maven-3.9.12\bin`

## 解决方案

### 步骤1：修改系统环境变量

1. **右键点击“此电脑” → “属性” → “高级系统设置” → “环境变量”**

2. **修改 JAVA_HOME**：
   - 当前值：`D:\Java jdk\jdk21`
   - 新值：`D:\RuntimeEnvs\Java\Java jdk\jdk21`

3. **修改 MAVEN_HOME**：
   - 当前值：`D:\DEV\apache-maven-3.9.12`
   - 新值：`D:\RuntimeEnvs\Java\apache-maven-3.9.12`

4. **验证 Path 变量**：
   - 确保 `%JAVA_HOME%\bin` 和 `%MAVEN_HOME%\bin` 已正确包含在 Path 中

### 步骤2：验证修复

1. **打开新的命令提示符**（重要！必须打开新的窗口使环境变量生效）

2. **执行以下命令验证**：
   ```cmd
   java -version
   mvn -version
   ```

3. **启动项目**：
   ```cmd
   # 启动后端
   cd d:\DevCode\TraeProjects
   mvn spring-boot:run

   # 启动前端
   cd d:\DevCode\TraeProjects\frontend
   npm run serve
   ```

## 预期结果

- 系统能够正确识别 Java 和 Maven 命令
- 项目能够正常启动和运行
- 前端能够成功连接到后端 API