package com.lhy.redisdemo.domain.entity;

import lombok.Data;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @since 2025/10/24 16:26
 */

@Data
public class IpInfo {
    private String country;

    private String city;

    private String Longitude;

    private String Latitude;
}
