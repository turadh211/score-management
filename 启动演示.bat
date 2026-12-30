@echo off
title 大学成绩管理系统 - Docker 演示
chcp 936 >nul
echo ================================================
echo    大学成绩管理系统  Docker 一键启动
echo ================================================
echo.
echo 正在启动容器，请稍等约 30 秒...
wsl -d Ubuntu -u root -- bash -lc "cd /mnt/d/score-management && docker compose up -d"
if errorlevel 1 goto fail
timeout /t 25 /nobreak >nul
echo.
echo 正在打开浏览器 http://localhost:8081
start "" http://localhost:8081
echo.
echo 演示账号：
echo    管理员  admin   / admin123
echo    教师    teacher / teacher123
echo    学生    student / student123
echo.
echo 后端接口 http://localhost:8082
echo 数据库   localhost:3307  root/123456
echo.
pause
exit /b 0

:fail
echo.
echo 启动失败：请先确认 WSL 与 Docker 可用
echo 可以在 PowerShell 里执行下面这条检查：
echo   wsl -d Ubuntu -u root -- docker version
pause
exit /b 1