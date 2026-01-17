# Property Management System - Load Testing

This directory contains load testing scripts and configurations for the Property Management System.

## Prerequisites

1. **Install JMeter**: Download and install Apache JMeter from [https://jmeter.apache.org/](https://jmeter.apache.org/)

2. **Start the Application**: Make sure the Property Management System is running on `http://localhost:8080`

3. **Database Setup**: Ensure MySQL and Redis are running and properly configured

## Running the Load Test

### On Windows:

```bash
run-load-test.bat
```

### On Linux/Mac:

```bash
chmod +x run-load-test.sh
./run-load-test.sh
```

## Load Test Configuration

The JMeter test plan (`load-test.jmx`) includes the following scenarios:

### 1. User Registration Thread Group
- **Threads**: 50 concurrent users
- **Loop Count**: 100 iterations per thread
- **Ramp-up Time**: 10 seconds
- **Total Requests**: 5,000 registration requests

### 2. User Login Thread Group
- **Threads**: 50 concurrent users
- **Loop Count**: 100 iterations per thread
- **Ramp-up Time**: 10 seconds
- **Total Requests**: 5,000 login requests

### 3. Property API Thread Group
- **Threads**: 100 concurrent users
- **Loop Count**: 200 iterations per thread
- **Ramp-up Time**: 20 seconds
- **Total Requests**: 20,000 property API requests

## Test Results

After the test completes, results are saved to:

- **JTL File**: `stress-test/results/load-test-results.jtl`
- **HTML Report**: `stress-test/results/html-report/index.html`

Open `index.html` in your browser to view the detailed performance report.

## Key Metrics to Monitor

1. **Response Time**
   - Average response time per request
   - 90th and 95th percentile response times
   - Maximum response time

2. **Throughput**
   - Requests per second
   - Transactions per second

3. **Error Rate**
   - Percentage of failed requests
   - Error messages and stack traces

4. **Resource Utilization**
   - CPU usage
   - Memory usage
   - Database connections
   - Redis cache hits/misses

## Customizing the Load Test

To modify the load test parameters:

1. Open `load-test.jmx` in JMeter GUI: `jmeter -t load-test.jmx`

2. Modify thread groups to change:
   - Number of threads (concurrent users)
   - Loop count (iterations per thread)
   - Ramp-up time

3. Save the test plan

4. Run the test using the script or JMeter GUI

## Analyzing Results

### View HTML Report
```bash
# Open the HTML report in your browser
open stress-test/results/html-report/index.html  # Mac
start stress-test/results/html-report/index.html # Windows
xdg-open stress-test/results/html-report/index.html # Linux
```

### View JTL File
The JTL file contains raw test data that can be:
- Imported into JMeter GUI for detailed analysis
- Processed with other tools (Grafana, Kibana, etc.)
- Analyzed with custom scripts

## Performance Targets

The system should meet the following performance targets:

| Metric                | Target               |
|-----------------------|----------------------|
| Registration Response | < 500ms (average)    |
| Login Response        | < 300ms (average)    |
| Property API Response | < 200ms (average)    |
| Error Rate            | < 1%                 |
| Throughput            | > 1000 requests/sec  |
