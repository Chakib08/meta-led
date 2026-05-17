SUMMARY="Led HAL for raspberry pi"
HOMEPAGE="https://gitlab.com/rdkb-dev/hal/hal_led"
LICENSE = "CLOSED"

SRC_URI = "git://gitlab.com/rdkb-dev/hal/hal_led.git;protocol=https;branch=main"
SRCREV = "${AUTOREV}"

S = "${WORKDIR}/git"

do_compile() {
    ${CC} ${CFLAGS} ${LDFLAGS} main.c -o hello-world
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello-world ${D}${bindir}
}


FILES_${PN} = "${bindir}/hello-world"
