## Spring AI Qwen 企业级智能问答系统

### 📋 项目简介

​	本项目基于 Spring Boot 3 + Spring AI 框架，开发了一款企业级智能 AI 问答系统。系统集成 Ollama 平台千问（Qwen）大语言模型，支持流式输出、多轮历史对话记忆，并融合百度智能云人脸识别技术，提供密码登录与人脸登录双重认证机制。前端采用 Vue.js + Element UI 构建商务科技风格界面，整体架构清晰、功能完整，可作为企业智能客服原型。

------

### ✨ 核心功能

#### 🤖 智能对话系统

- **基础问答**：集成千问大模型，支持普通对话与角色设定
- **流式输出**：采用 SSE 技术实现 AI 回复逐字显示
- **多轮记忆**：数据库存储对话历史，支持上下文连贯对话

---

#### 🔐 用户认证系统

- **密码登录**：手机号+密码验证，MyBatis-Plus 条件查询
- **人脸登录**：集成百度智能云 API，摄像头实时人脸比对
- **人脸注册**：人脸特征云端存储，实现多模态认证

---

#### 📚 历史记录管理

- **会话存储**：自动分配 sessionId，成对存储问答内容
- **历史查询**：按用户名检索，时间倒序展示会话列表
- **会话切换**：左侧边栏快速切换不同对话

---

#### 👤 用户信息管理

- **CRUD 操作**：用户增删改查，统一 ResultVO 返回格式
- **状态控制**：支持用户状态设置（正常/异常）

----

#### 🎨 前端界面设计

- **商务科技风**：深蓝渐变背景 + 绿色按钮 + 毛玻璃效果
- **响应式布局**：适配不同屏幕尺寸
- **Markdown 渲染**：支持代码块高亮、表格列表等

```text
┌─────────────────────────────────────────────────────────────┐
│                        前端展示层                             │
│    Vue.js 3   │   Element UI   │   Axios   │   marked.js   │
└─────────────────────────────────────────────────────────────┘
                              │ HTTP/JSON
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                       控制器层 (Controller)                   │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────┐ │
│  │AccController│ │QwenController│ │HistoryController│UserCtrl│ │
│  └─────────────┘ └─────────────┘ └─────────────┘ └─────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                        服务层 (Service)                       │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────┐ │
│  │  AccService │ │  QwenService │ │HistoryService│UserService│ │
│  └─────────────┘ └─────────────┘ └─────────────┘ └─────────┘ │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                  数据访问层与外部接口                          │
│  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐           │
│  │MyBatis-Plus │ │   Ollama    │ │  百度智能云  │           │
│  │   MySQL     │ │  Qwen模型   │ │  人脸API    │           │
│  └─────────────┘ └─────────────┘ └─────────────┘           │
└─────────────────────────────────────────────────────────────┘
```



### 📁 项目结构

```text
SpringAIQwen3/
├── src/main/java/com.qwen.ai.www/
│   ├── controller/           # 控制器层
│   │   ├── AccController     # 登录注册控制器
│   │   ├── QwenController    # AI对话控制器
│   │   ├── HistoryController # 历史记录控制器
│   │   ├── UserController    # 用户管理控制器
│   │   └── ViewController    # 视图跳转控制器
│   ├── service/              # 服务层
│   │   ├── impl/             # 服务实现类
│   │   └── *Service.java     # 服务接口
│   ├── mapper/               # 数据访问层
│   │   ├── UserMapper        # 用户数据操作
│   │   └── HistoryMapper     # 历史记录操作
│   ├── entities/             # 实体类
│   │   ├── models/           # 数据模型
│   │   └── dto/              # 数据传输对象
│   └── vo/                   # 视图对象
│       └── ResultVO          # 统一返回格式
├── src/main/resources/
│   ├── templates/            # 前端页面
│   │   ├── acco/             # 登录相关页面
│   │   ├── qwen/             # AI对话页面
│   │   ├── pages/            # 其他页面
│   │   └── index.html        # 主页面
│   ├── static/               # 静态资源
│   │   ├── css/              # 样式文件
│   │   ├── js/               # JavaScript文件
│   │   └── image/            # 图片资源
│   └── application.properties # 配置文件
└── pom.xml                   # 项目依赖
```

---



### 快速开始

#### 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+
- Ollama（已安装千问模型）
- Node.js 14+（可选，前端开发）

#### 安装步骤

1. **克隆项目**

```bash
git clone https://github.com/your-repo/SpringAIQwen3.git
cd SpringAIQwen3
```

2. **配置数据库**

````bash
CREATE DATABASE ai_qwen CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
````

3. **修改配置文件**

​	编辑 `src/main/resources/application.properties`：

```properties
# 数据库配置
spring.datasource.url=jdbc:mysql://localhost:3306/ai_qwen?useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=yourpassword

# 百度智能云配置
baidu.face.appId=your_app_id
baidu.face.apiKey=your_api_key
baidu.face.secretKey=your_secret_key
```

4. **启动Ollama**

```bash
ollama serve
ollama pull qwen2.5
```

5. **启动项目**

```bash
mvn spring-boot:run
```

6. **访问系统**

​	浏览器打开 `http://localhost:8080`



### 📊 数据库设计

#### user_tb（用户表）

| 字段名      | 类型    | 说明                |
| :---------- | :------ | :------------------ |
| user_id     | INT     | 主键ID，自增        |
| user_name   | VARCHAR | 用户名              |
| user_phone  | VARCHAR | 手机号（唯一）      |
| password    | VARCHAR | 密码                |
| face_id     | VARCHAR | 百度云人脸ID        |
| user_status | INT     | 状态（1正常/0异常） |
| user_image  | VARCHAR | 用户头像            |
| ...         | ...     | ...                 |

#### history_tb（历史记录表）

| 字段名      | 类型     | 说明         |
| :---------- | :------- | :----------- |
| id          | INT      | 主键ID，自增 |
| question    | TEXT     | 用户问题     |
| answer      | TEXT     | AI回答       |
| username    | VARCHAR  | 用户名       |
| create_time | DATETIME | 创建时间     |
| session_id  | INT      | 会话ID       |
| parent_id   | INT      | 父级ID       |

------

### 🎯 核心接口

#### 1️⃣用户认证

| 方法 | 路径               | 说明     |
| :--- | :----------------- | :------- |
| GET  | /api/acc/loginPwd  | 密码登录 |
| POST | /api/acc/faceLogin | 人脸登录 |
| POST | /api/acc/register  | 人脸注册 |

#### 2️⃣AI对话

| 方法 | 路径                       | 说明                 |
| :--- | :------------------------- | :------------------- |
| GET  | /api/qwen/chat             | 基础问答             |
| POST | /api/qwen/chat-stream-json | 流式输出（JSON格式） |
| POST | /api/qwen/chatHistory      | 多轮历史对话         |

#### 3️⃣历史记录

| 方法 | 路径                       | 说明         |
| :--- | :------------------------- | :----------- |
| POST | /api/history/saveToMySQL   | 保存对话     |
| GET  | /api/history/switchHistory | 切换会话     |
| GET  | /api/history/getHistory    | 获取历史列表 |

------

### 🎨 界面预览

| 页面         | 特点                               |
| :----------- | :--------------------------------- |
| **登录页面** | 白色毛玻璃卡片，绿色渐变按钮       |
| **对话页面** | 深蓝科技风，蓝色气泡消息，流式输出 |
| **历史页面** | 左侧会话列表，右侧对话内容         |
| **系统首页** | 科技商务卡片，数据统计展示         |

------

### 🤝 团队协作

- **版本管理**：Git + GitHub，规范提交信息
- **任务分工**：前端组、后端组、测试组明确职责
- **沟通机制**：每日站会及时同步进度
- **代码审查**：相互审查确保代码质量

------

### 📈 未来展望

- 接入更多AI模型（GPT、Claude等）
- 增加语音输入与输出功能
- 支持多租户企业版
- 优化对话记忆算法
- 增加数据分析与可视化

------

### 📄 许可证

本项目仅供学习交流使用。