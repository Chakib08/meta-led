SUMMARY = "LED Control Application for RDK Broadband"
DESCRIPTION = "Command-line utility for controlling LED brightness, patterns, and triggers"
HOMEPAGE = "https://gitlab.com/rdkb-dev/hal/hal_led"
LICENSE = "CLOSED"
SECTION = "console"

# Reuse the same source as hal-led
SRCREV = "${AUTOREV}"
SRC_URI = "git://gitlab.com/rdkb-dev/hal/hal_led.git;protocol=https;branch=main"

S = "${WORKDIR}/git"

inherit cmake

# Depend on the hal-led library
DEPENDS = "hal-led"

# Override CMake to only build led_app
# We'll compile manually to avoid building everything
do_compile() {
    cd ${B}
    ${CC} ${CFLAGS} -I${STAGING_INCDIR} ${LDFLAGS} \
        -o led_app \
        ${S}/led_app.c \
        -L${STAGING_LIBDIR} -lled_hal
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${B}/led_app ${D}${bindir}/
}

FILES:${PN} = "${bindir}/led_app"

# Ensure runtime dependency on the library
RDEPENDS:${PN} = "hal-led"
