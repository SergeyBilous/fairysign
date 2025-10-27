package ru.home.fairysign;


public class CrptApi {
    private java.time.Instant periodStart;
    private java.time.Instant periodEnd;
    private int requestsLimit;
    private int executedRequests;
    java.util.concurrent.TimeUnit timeUnit;

    public CrptApi(java.util.concurrent.TimeUnit timeUnit, int requestsLimit) {
        periodStart = null;
        this.requestsLimit = requestsLimit;
        this.executedRequests = 0;
        this.timeUnit = timeUnit;
    }

    public synchronized Object getRequest(Object request, String sign) throws InterruptedException {
        java.time.Instant requestTime = java.time.Instant.now();
        if (periodStart == null || requestTime.isAfter(periodEnd)) {
            periodStart = requestTime;
            periodEnd = requestTime.plus(1, timeUnit.toChronoUnit());
        }
        if (executedRequests < requestsLimit) {
            executedRequests++;
            return createDocument(request, sign);

        } else {

            wait(periodEnd.toEpochMilli() - requestTime.toEpochMilli());
            requestTime= java.time.Instant.now();
            periodStart=requestTime;
            periodEnd = requestTime.plus(1, timeUnit.toChronoUnit());
            executedRequests++;
            return createDocument(request, sign);
        }
    }

    private Object createDocument(Object request, String sign) {
        return "";  // Создание документа
    }

}
