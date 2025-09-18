package com.example.homework.lab2

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

// Lớp cha SmartDevice (thiết bị thông minh)
open class SmartDevice(val name: String, val category: String) {

    // Trạng thái thiết bị: on / off / offline
    var deviceStatus: String = "offline"
        protected set

    // Loại thiết bị (TV, Light...), mặc định là unknown
    open val deviceType = "unknown"

    // Bật thiết bị → đổi trạng thái sang on
    open fun turnOn() {
        deviceStatus = "on"
    }

    // Tắt thiết bị → đổi trạng thái sang off
    open fun turnOff() {
        deviceStatus = "off"
    }

    // In thông tin cơ bản của thiết bị
    open fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

// Lớp SmartTvDevice kế thừa từ SmartDevice
class SmartTvDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart TV"

    // Âm lượng và kênh TV được giới hạn bởi RangeRegulator
    private var speakerVolume by RangeRegulator(initialValue = 2, minValue = 0, maxValue = 100)
    private var channelNumber by RangeRegulator(initialValue = 1, minValue = 0, maxValue = 200)

    // Tăng âm lượng khi TV đang bật
    fun increaseSpeakerVolume() {
        if (deviceStatus == "on") {
            speakerVolume++
            println("Âm lượng tăng lên $speakerVolume.")
        } else {
            println("TV đang tắt. Không thể tăng âm lượng.")
        }
    }

    // Giảm âm lượng khi TV đang bật
    fun decreaseSpeakerVolume() {
        if (deviceStatus == "on") {
            speakerVolume--
            println("Âm lượng giảm xuống $speakerVolume.")
        } else {
            println("TV đang tắt. Không thể giảm âm lượng.")
        }
    }

    // Chuyển sang kênh kế tiếp
    fun nextChannel() {
        if (deviceStatus == "on") {
            channelNumber++
            println("Chuyển sang kênh $channelNumber.")
        } else {
            println("TV đang tắt. Không thể đổi kênh.")
        }
    }

    // Quay lại kênh trước đó
    fun previousChannel() {
        if (deviceStatus == "on") {
            channelNumber--
            println("Quay lại kênh $channelNumber.")
        } else {
            println("TV đang tắt. Không thể đổi kênh.")
        }
    }

    // Khi bật TV, in thông tin trạng thái âm lượng và kênh hiện tại
    override fun turnOn() {
        super.turnOn()
        println(
            "$name đã bật. Âm lượng hiện tại là $speakerVolume và kênh số $channelNumber."
        )
    }

    // Khi tắt TV
    override fun turnOff() {
        super.turnOff()
        println("$name đã tắt.")
    }
}

// Lớp SmartLightDevice kế thừa từ SmartDevice
class SmartLightDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart Light"

    // Độ sáng được giới hạn từ 0 đến 100
    private var brightnessLevel by RangeRegulator(initialValue = 0, minValue = 0, maxValue = 100)

    // Tăng độ sáng khi đèn bật
    fun increaseBrightness() {
        if (deviceStatus == "on") {
            brightnessLevel++
            println("Độ sáng tăng lên $brightnessLevel.")
        } else {
            println("Đèn đang tắt. Không thể tăng độ sáng.")
        }
    }

    // Giảm độ sáng khi đèn bật
    fun decreaseBrightness() {
        if (deviceStatus == "on") {
            brightnessLevel--
            println("Độ sáng giảm xuống $brightnessLevel.")
        } else {
            println("Đèn đang tắt. Không thể giảm độ sáng.")
        }
    }

    // Khi bật đèn, đặt độ sáng mặc định = 2
    override fun turnOn() {
        super.turnOn()
        brightnessLevel = 2
        println("$name đã bật. Độ sáng hiện tại là $brightnessLevel.")
    }

    // Khi tắt đèn, đặt độ sáng = 0
    override fun turnOff() {
        super.turnOff()
        brightnessLevel = 0
        println("Đèn thông minh đã tắt.")
    }
}

// Lớp SmartHome để quản lý TV và Đèn
class SmartHome(
    private val smartTvDevice: SmartTvDevice,
    private val smartLightDevice: SmartLightDevice
) {
    // Biến đếm số thiết bị đang bật
    var deviceTurnOnCount = 0
        private set

    // Bật TV nếu chưa bật
    fun turnOnTv() {
        if (smartTvDevice.deviceStatus != "on") {
            deviceTurnOnCount++
            smartTvDevice.turnOn()
        }
    }

    // Tắt TV nếu đang bật
    fun turnOffTv() {
        if (smartTvDevice.deviceStatus == "on") {
            deviceTurnOnCount--
            smartTvDevice.turnOff()
        }
    }

    // Các thao tác điều khiển TV
    fun increaseTvVolume() = smartTvDevice.increaseSpeakerVolume()
    fun decreaseTvVolume() = smartTvDevice.decreaseSpeakerVolume()
    fun changeTvChannelToNext() = smartTvDevice.nextChannel()
    fun changeTvChannelToPrevious() = smartTvDevice.previousChannel()
    fun printSmartTvInfo() = smartTvDevice.printDeviceInfo()

    // Bật đèn nếu chưa bật
    fun turnOnLight() {
        if (smartLightDevice.deviceStatus != "on") {
            deviceTurnOnCount++
            smartLightDevice.turnOn()
        }
    }

    // Tắt đèn nếu đang bật
    fun turnOffLight() {
        if (smartLightDevice.deviceStatus == "on") {
            deviceTurnOnCount--
            smartLightDevice.turnOff()
        }
    }

    // Các thao tác điều khiển Đèn
    fun increaseLightBrightness() = smartLightDevice.increaseBrightness()
    fun decreaseLightBrightness() = smartLightDevice.decreaseBrightness()
    fun printSmartLightInfo() = smartLightDevice.printDeviceInfo()

    // Tắt tất cả thiết bị
    fun turnOffAllDevices() {
        turnOffTv()
        turnOffLight()
    }
}

// Lớp RangeRegulator dùng để giới hạn giá trị trong khoảng min..max
class RangeRegulator(
    initialValue: Int,
    private val minValue: Int,
    private val maxValue: Int
) : ReadWriteProperty<Any?, Int> {

    private var fieldData = initialValue

    override fun getValue(thisRef: Any?, property: KProperty<*>): Int = fieldData

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int) {
        if (value in minValue..maxValue) {
            fieldData = value
        }
    }
}

// Hàm main để kiểm thử
fun main() {
    val tv = SmartTvDevice("Android TV", "Giải trí")
    val light = SmartLightDevice("Google Light", "Tiện ích")
    val smartHome = SmartHome(tv, light)

    // Bật TV và test các chức năng
    smartHome.turnOnTv()
    smartHome.increaseTvVolume()
    smartHome.decreaseTvVolume()
    smartHome.changeTvChannelToNext()
    smartHome.changeTvChannelToPrevious()
    smartHome.printSmartTvInfo()

    // Bật Đèn và test các chức năng
    smartHome.turnOnLight()
    smartHome.increaseLightBrightness()
    smartHome.decreaseLightBrightness()
    smartHome.printSmartLightInfo()

    // In số lượng thiết bị đang bật
    println("Số thiết bị đang bật: ${smartHome.deviceTurnOnCount}")

    // Tắt toàn bộ thiết bị
    smartHome.turnOffAllDevices()
    println("Số thiết bị đang bật sau khi tắt tất cả: ${smartHome.deviceTurnOnCount}")
}
