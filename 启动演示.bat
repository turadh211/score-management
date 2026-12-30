@echo off
chcp 65001 >nul
echo ================================================
echo   大学成绩管理系统 - Docker 一键启动演示
echo ================================================
echo 正在启动 WSL 与容器，请稍等约 30 秒...
wsl -d Ubuntu -u root -- bash -lc "cd /mnt/d/score-management && docker compose up -d"
if errorlevel 1 (
  echo.
  echo 启动失败：请确认已安装 WSL 和 Docker（在 Ubuntu 里执行 docker --version 有输出）
  pause
  exit /b 1
)
echo 等待服务就绪...
timeout /t 25 /nobreak >nul
echo.
echo 正在打开浏览器： http://localhost:8081
start "" http://localhost:8081
echo.
echo 演示账号：
echo   管理员 admin/admin123
echo   教师   teacher/teacher123
echo   学生   student/student123
echo.
echo 后端接口： http://localhost:8082
echo 数据库：   localhost:3307  (root/123456)
echo.
pause
