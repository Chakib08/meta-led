This README file contains information on the contents of the meta-led layer.

Please see the corresponding sections below for details.

Dependencies
============
No dependencies
  
Patches
=======

Please submit any patches against the meta-led layer to mohamed.lamine.kartobi@gmail.com
and cc: the maintainer:

Maintainer: Mohamed Lamine KARTOBI mohamed.lamine.kartobi@gmail.com

Table of Contents
=================

  I. Adding the meta-led layer to your build
 II. Misc


I. Adding the meta-led layer to your build
=================================================

Run 'bitbake-layers add-layer meta-led'

II. Misc
========

Build LED API (HAL Led), test integration app, and features test app
```bash
bitbake hal-led
bitbake led-test
bitbake led-app
```
