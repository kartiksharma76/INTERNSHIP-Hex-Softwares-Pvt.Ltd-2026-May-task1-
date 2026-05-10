@echo off
set "BIN_PATH=C:\Users\kartik sharma\AppData\Roaming\Antigravity\User\workspaceStorage\d44f3b68db5d0b2e92959cdf53333578\redhat.java\jdt_ws\ATM_Banking_System_4c89aebf\bin"
set "LIB_PATH=ATM_Banking\lib\mysql-connector-j-8.4.0.jar"

echo Starting ATM Banking System...
java -cp "%LIB_PATH%;%BIN_PATH%" src.Login
pause
