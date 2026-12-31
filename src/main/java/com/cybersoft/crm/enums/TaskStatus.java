package com.cybersoft.crm.enums;

/**
 * Trạng thái công việc theo đề bài.
 * Entity {@code Status} lưu trên DB; enum này dùng khi cần so sánh / map tên trạng thái.
 */
public enum TaskStatus {
    CHUA_BAT_DAU("Chưa bắt đầu"),
    DANG_THUC_HIEN("Đang thực hiện"),
    DA_HOAN_THANH("Đã hoàn thành");

    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
