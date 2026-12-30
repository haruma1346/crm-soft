<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="row g-3 mb-4">
    <div class="col-md-3">
        <div class="card stat-card">
            <div class="card-body">
                <div class="text-muted small">Tổng công việc</div>
                <div class="fs-3 fw-bold">${stats.total}</div>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card stat-card">
            <div class="card-body">
                <div class="text-muted small">Chưa bắt đầu</div>
                <div class="fs-3 fw-bold text-secondary">${stats.notStarted}</div>
                <div class="progress mt-2">
                    <div class="progress-bar bg-secondary" style="width:${stats.notStartedPercent}%"></div>
                </div>
                <div class="small mt-1">${stats.notStartedPercent}%</div>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card stat-card">
            <div class="card-body">
                <div class="text-muted small">Đang thực hiện</div>
                <div class="fs-3 fw-bold text-primary">${stats.inProgress}</div>
                <div class="progress mt-2">
                    <div class="progress-bar bg-primary" style="width:${stats.inProgressPercent}%"></div>
                </div>
                <div class="small mt-1">${stats.inProgressPercent}%</div>
            </div>
        </div>
    </div>
    <div class="col-md-3">
        <div class="card stat-card">
            <div class="card-body">
                <div class="text-muted small">Đã hoàn thành</div>
                <div class="fs-3 fw-bold text-success">${stats.completed}</div>
                <div class="progress mt-2">
                    <div class="progress-bar bg-success" style="width:${stats.completedPercent}%"></div>
                </div>
                <div class="small mt-1">${stats.completedPercent}%</div>
            </div>
        </div>
    </div>
</div>
