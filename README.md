# Spring Boot Log Analyzer

<div align="center">

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Multi-threaded](https://img.shields.io/badge/Multi--Threaded-Enabled-green?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

**A high-performance, multi-threaded log analysis tool for Spring Boot applications**

</div>

## 📊 Overview

The **Spring Boot Log Analyzer** is a robust Java application designed to process and analyze Spring Boot log files efficiently. It provides comprehensive statistics on log patterns, performance metrics, and error tracking through parallel processing capabilities.

## ✨ Key Features

- 🚀 **Multi-threaded Processing**: Parallel analysis of multiple log files
- 📈 **Comprehensive Statistics**: Detailed breakdown by log levels (INFO, WARN, ERROR)
- 🔍 **Logger Activity Analysis**: Identify the most active components in your application
- ⚡ **Dual Processing Modes**: Choose between Simple Threads or ExecutorService
- 📊 **Performance Metrics**: Track error rates and logging patterns
- 🎯 **Spring Boot Optimized**: Specifically designed for Spring Boot log formats

## 🏗️ Project Architecture

```plaintext
Spring-Boot-Log-Analyzer/
├── src/
│   ├── LogEntry.java          # Immutable log entry model
│   ├── LogParser.java         # Log line parsing engine
│   ├── LogFileThread.java     # Thread-based file processor
│   └── Main.java              # Application entry point
├── logs/                      # Directory for log files
├── out/                       # Compiled class files
└── .gitignore                # Git exclusion rules
```

## 🚀 Quick Start

### Prerequisites

- **Java JDK 17** or higher
- Spring Boot log files (standard format)
- Git (for repository cloning)

### Installation & Execution

#### 1️⃣ Clone Repository
```bash
git clone https://github.com/Mohamed-Amine-NIHMATOUALLAH/SpringBoot-Log-Analyzer.git
cd Spring-Boot-Log-Analyzer
```

#### 2️⃣ Prepare Log Files
```bash
# Place your Spring Boot .log files in the logs/ directory
mkdir -p logs
cp /path/to/your/logs/*.log logs/
```

#### 3️⃣ Compile Project
```bash
# Compile all Java source files
javac src/*.java -d out/production/Spring-Boot-Log-Analyzer
```

#### 4️⃣ Run Application
```bash
# Execute the main class
java -cp out/production/Spring-Boot-Log-Analyzer Main
```

## 🔧 Core Components

### LogEntry.java
Immutable data class representing a single log entry:
```java
public record LogEntry(
    LocalDateTime timestamp,
    LogLevel level,
    String logger,
    String message
) {}
```

### LogParser.java
Advanced parsing engine with:
- **Line validation** (minimum length checks)
- **Timestamp extraction** with pattern matching
- **Log level detection** (INFO, WARN, ERROR)
- **Logger identification** from class/package names
- **Message content parsing**

### LogFileThread.java
Thread-based file processor implementing:
- **Concurrent file reading**
- **Real-time statistics aggregation**
- **Exception handling** for malformed logs

### Main.java
Orchestration layer featuring:
- **Thread management** (Simple vs ExecutorService)
- **Result aggregation** from multiple files
- **Statistical analysis** and reporting

## 📈 Statistical Output

The analyzer generates comprehensive reports including:

```yaml
Processing with ExecutorService...
Total entries: 147,285
ERROR level: 14,823
INFO level: 110,480
WARN level: 21,982
Most active logger: com.example.ecommerce with 147,285 logs
Error frequency: 10.07%
```

## 🔄 Processing Methods

### Simple Threads
- One dedicated thread per log file
- Simple implementation and debugging
- Suitable for smaller file sets

### ExecutorService (Recommended)
- Reusable thread pool for optimal performance
- Better resource management
- Ideal for large-scale log analysis

## 📝 Log Format Support

The analyzer supports standard Spring Boot log formats:

```plaintext
2023-01-15 10:30:45.123  INFO  com.example.Application - Starting application
2023-01-15 10:30:45.456  ERROR com.example.Service - Database connection failed
2023-01-15 10:30:46.789  WARN  com.example.Controller - Slow request detected
```

## 🎯 Use Cases

- **Performance Monitoring**: Track error rates and warning patterns
- **Debugging Assistance**: Identify most active and problematic components
- **Capacity Planning**: Understand logging volume and patterns
- **Compliance Reporting**: Generate audit trails from application logs

## ⚙️ Configuration

### Memory Settings
For large log files, adjust JVM memory:
```bash
java -Xmx2G -cp out/production/Spring-Boot-Log-Analyzer Main
```

### Thread Pool Configuration
Customize in `Main.java`:
```java
ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
```

## 🐛 Troubleshooting

### Common Issues

1. **No log files found**
    - Ensure files are in `logs/` directory
    - Verify file extensions (.log)

2. **Compilation errors**
    - Confirm Java 17+ installation
    - Check classpath configuration

3. **Memory issues with large files**
    - Increase JVM heap size with `-Xmx` parameter

### Log Format Validation
Ensure your logs match Spring Boot default format:
- Timestamp: `YYYY-MM-DD HH:MM:SS.SSS`
- Log level: INFO, WARN, ERROR, DEBUG, TRACE
- Logger: Full package and class name

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

```text
MIT License

Copyright (c) 2024 Spring Boot Log Analyzer

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## 🤝 Contributing

We welcome contributions! Please see our contributing guidelines for details on:
- Code style standards
- Pull request process
- Issue reporting



---

<div align="center">

**Built with ❤️ for the Spring Boot community**

*Simplify your log analysis with multi-threaded performance*

</div>