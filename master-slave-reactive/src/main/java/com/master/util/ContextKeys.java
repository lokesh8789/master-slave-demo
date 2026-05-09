package com.master.util;

import com.master.enums.DataSourceType;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ContextKeys {
    public static final Class<DataSourceType> DB_TYPE = DataSourceType.class;
}
