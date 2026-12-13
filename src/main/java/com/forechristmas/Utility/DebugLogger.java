package com.forechristmas.Utility;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.forechristmas.Forechristmas;

public class DebugLogger {
	public static final Logger LOGGER = LoggerFactory.getLogger(Forechristmas.MOD_ID);

    public static void log(String msg){
        LOGGER.info(msg);
    }
}
