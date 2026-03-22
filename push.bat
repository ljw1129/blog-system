@echo off
cd /d D:\workspace\helloworld\blog-system
git init 2>nul
git add .
git commit -m "Initial commit: blog system with Spring Boot backend"
git branch -M main
git remote add origin git@github.com:ljw1129/blog-system.git
git push -u origin main
echo Done
pause