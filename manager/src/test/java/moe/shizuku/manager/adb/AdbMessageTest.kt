package moe.shizuku.manager.adb

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AdbMessageTest {

    @Test
    fun validatesWellFormedPayload() {
        val message = AdbMessage(AdbProtocol.A_CNXN, 1, 0, byteArrayOf(1, 2, 3))

        assertTrue(message.validate())
    }

    @Test
    fun rejectsPayloadLengthMismatch() {
        val message = AdbMessage(
            AdbProtocol.A_CNXN,
            1,
            0,
            4,
            6,
            AdbProtocol.A_CNXN xor -1,
            byteArrayOf(1, 2, 3)
        )

        assertFalse(message.validate())
    }

    @Test
    fun rejectsNegativePayloadLength() {
        val message = AdbMessage(
            AdbProtocol.A_CNXN,
            1,
            0,
            -1,
            0,
            AdbProtocol.A_CNXN xor -1,
            null
        )

        assertFalse(message.validate())
    }

    @Test
    fun rejectsInvalidMagic() {
        val message = AdbMessage(
            AdbProtocol.A_CNXN,
            1,
            0,
            byteArrayOf(1)
        )
        val invalid = AdbMessage(
            message.command,
            message.arg0,
            message.arg1,
            message.data_length,
            message.data_crc32,
            0,
            message.data
        )

        assertFalse(invalid.validate())
    }
}
