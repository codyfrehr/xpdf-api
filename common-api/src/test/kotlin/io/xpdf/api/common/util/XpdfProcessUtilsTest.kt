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
package io.xpdf.api.common.util

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import java.util.concurrent.ExecutionException
import java.util.concurrent.TimeUnit

class XpdfProcessUtilsTest {

    @Test
    fun `should read output`() {
        // when
        val result = XpdfProcessUtils.readOutputAsync(ByteArrayInputStream("some output".toByteArray()))

        // then
        result.get(10, TimeUnit.SECONDS) shouldBe "some output"
    }

    @Test
    fun `should throw exception when unable to read output`() {
        // given
        val exception = IOException("some message")
        val outputStream = object : InputStream() {
            override fun read(): Int = throw exception
        }

        // when then
        shouldThrow<ExecutionException> {
            XpdfProcessUtils.readOutputAsync(outputStream).get(10, TimeUnit.SECONDS)
        }.cause shouldBe exception
    }

}
