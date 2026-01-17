@echo off
REM Property Management System Load Test Script for Windows

echo Starting Property Management System Load Test...
echo =============================================

REM Create results directory
if not exist "stress-test\results" mkdir "stress-test\results"

REM Check if JMeter is installed
where jmeter >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo JMeter is not installed. Please install JMeter first.
    echo Download from: https://jmeter.apache.org/download_jmeter.cgi
    pause
    exit /b 1
)

REM Run JMeter load test
echo Running load test with 50 concurrent users for registration...
echo Running load test with 50 concurrent users for login...
echo Running load test with 100 concurrent users for property API...

jmeter -n -t stress-test\load-test.jmx ^
       -l stress-test\results\load-test-results.jtl ^
       -e -o stress-test\results\html-report ^
       -JtestDuration=300

echo.
echo =============================================
echo Load test completed!
echo Results saved to: stress-test\results\load-test-results.jtl
echo HTML report generated at: stress-test\results\html-report\index.html
echo.
echo You can view the HTML report by opening the index.html file in a browser.
pause
