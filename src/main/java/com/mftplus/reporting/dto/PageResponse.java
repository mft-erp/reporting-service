
package com.mftplus.reporting.dto;

import org.springframework.data.domain.Page;
import java.util.List;

/**
 * نمایش‌دهنده ساختار استاندارد پاسخ صفحه‌بندی‌شده برای داده‌های API است.
 *
 * <p>این کلاس اطلاعات مربوط به محتوای صفحه، شماره صفحه فعلی،
 * تعداد آیتم‌های هر صفحه، تعداد کل عناصر، تعداد کل صفحات
 * و وضعیت اولین و آخرین صفحه را نگهداری می‌کند.
 *
 * <p>با استفاده از متد {@link #from(Page)} می‌توان یک شیء
 * از نوع {@link Page} را به این ساختار تبدیل کرد.
 *
 * @param <T> نوع داده‌های موجود در محتوای صفحه
 * @author Mahdi Termeh
 * @since 1.0.0
 */
public record PageResponse<T>(

        /** فهرست داده‌های موجود در صفحه فعلی را نگهداری می‌کند. */
        List<T> content,

        /** شماره صفحه فعلی را مشخص می‌کند. */
        int page,

        /** تعداد آیتم‌های درخواستی برای هر صفحه را مشخص می‌کند. */
        int size,

        /** تعداد کل عناصر موجود را در تمام صفحات مشخص می‌کند. */
        long totalElements,

        /** تعداد کل صفحات موجود را مشخص می‌کند. */
        int totalPages,

        /** مشخص می‌کند که آیا صفحه فعلی اولین صفحه است یا خیر. */
        boolean first,

        /** مشخص می‌کند که آیا صفحه فعلی آخرین صفحه است یا خیر. */
        boolean last

) {

    /**
     * یک شیء از نوع {@link Page} را به ساختار {@link PageResponse} تبدیل می‌کند.
     *
     * @param page شیء صفحه‌بندی‌شده حاوی داده‌ها و اطلاعات صفحه‌بندی
     * @param <T> نوع داده‌های موجود در صفحه
     * @return پاسخ استاندارد صفحه‌بندی‌شده
     */
    public static <T> PageResponse<T> from(Page<T> page) {

        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }
}
