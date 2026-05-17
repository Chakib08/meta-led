SUMMARY = "LED Control Application for RDK Broadband"
DESCRIPTION = "Command-line utility for controlling LED brightness, patterns, and triggers"
HOMEPAGE = "https://gitlab.com/rdkb-dev/hal/hal_led"
LICENSE = "CLOSED"
SECTION = "console"

SRC_URI = "git://gitlab.com/rdkb-dev/hal/hal_led.git;protocol=https;branch=main"
SRCREV = "2b8d916ce8294d796b9d6f0b2bb7ab43826065cb"
PV = "1.0+git${SRCPV}"

S = "${WORKDIR}/git"

inherit cmake

# Depend on the hal-led library
DEPENDS = "hal-led"

# Build only led_app, not the library or test
EXTRA_OECMAKE = "-DBUILD_APP=ON -DBUILD_TEST=OFF"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/bin/led_app ${D}${bindir}/
}

FILES:${PN} = "${bindir}/led_app"

# Ensure runtime dependency on the library
RDEPENDS:${PN} = "hal-led"
