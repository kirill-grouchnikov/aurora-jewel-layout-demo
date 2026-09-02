# Demo for Aurora Form Layout under Jewel

This repository has a sample implementation of integrating the [Jewel](https://jewel-ui.dev/)
theme with Aurora's port of `FormLayout`. The two main pieces are:

* `JewelFormCortex` that sets up the default text style and Jewel-specific component factory
* `JewelFormsComponentFactory` that returns Jewel-specific labels, buttons and dividers

The overall structure of the integration needs the following pieces:

* `SwingBridgeTheme` or `IntUiTheme` for the top level Jewel theme
* Optional `DecoratedWindow` if you want to take advantage of the custom window title pane 
enhancements under JetBrains Runtime (JBR)
* `JewelFormCortex` wrapping your `FormLayout` based UI content

<img src="https://raw.githubusercontent.com/kirill-grouchnikov/aurora-jewel-layout-demo/main/docs/images/theming/skins/sample1.png" border=0>
<img src="https://raw.githubusercontent.com/kirill-grouchnikov/aurora-jewel-layout-demo/main/docs/images/theming/skins/sample2.png" border=0>
