/*
 * Common - The components shared between Xpdf APIs (https://xpdf.io)
 * Copyright © 2024 xpdf.io (info@xpdf.io)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, version 3.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */
package io.xpdf.api.common.util;

import lombok.val;
import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/**
 * Utilities for running <em>Xpdf</em> executables.
 *
 * @since 1.2.1
 */
public class XpdfProcessUtils {

    private XpdfProcessUtils() {
    }

    /**
     * Starts reading a process output stream in the background.
     *
     * <br><br> The output of a process must be read while the process is running.
     * Otherwise, a process with a lot of output will fill the buffer of its stream, and then wait forever for it to be read.
     *
     * @param outputStream standard output or error output of a process
     * @return {@link Future} with the complete output
     * @since 1.2.1
     */
    public static Future<String> readOutputAsync(InputStream outputStream) {
        val task = new FutureTask<String>(() -> IOUtils.toString(outputStream, Charset.defaultCharset()));
        val thread = new Thread(task, "xpdf-output-reader");
        thread.setDaemon(true);
        thread.start();
        return task;
    }

}
