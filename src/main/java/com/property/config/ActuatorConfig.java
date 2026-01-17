package com.property.config;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.OperatingSystemMXBean;

@Component
public class ActuatorConfig {

    @Component
    public static class MemoryHealthIndicator implements HealthIndicator {

        @Override
        public Health health() {
            MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
            long usedMemory = memoryBean.getHeapMemoryUsage().getUsed() / (1024 * 1024);
            long maxMemory = memoryBean.getHeapMemoryUsage().getMax() / (1024 * 1024);
            double usagePercent = (double) usedMemory / maxMemory * 100;

            Health.Builder builder = Health.up()
                    .withDetail("used.memory", usedMemory + " MB")
                    .withDetail("max.memory", maxMemory + " MB")
                    .withDetail("usage.percent", String.format("%.2f%%", usagePercent));

            if (usagePercent > 90) {
                return builder.down().withDetail("error", "Memory usage is too high").build();
            }

            return builder.build();
        }
    }

    @Component
    public static class SystemLoadHealthIndicator implements HealthIndicator {

        @Override
        public Health health() {
            OperatingSystemMXBean osBean = ManagementFactory.getOperatingSystemMXBean();
            double systemLoad = osBean.getSystemLoadAverage();

            Health.Builder builder = Health.up()
                    .withDetail("available.processors", osBean.getAvailableProcessors())
                    .withDetail("system.load.average", systemLoad);

            int availableProcessors = osBean.getAvailableProcessors();
            if (systemLoad > availableProcessors * 2) {
                return builder.down().withDetail("error", "System load is too high").build();
            }

            return builder.build();
        }
    }
}
