package user.jpauldoe.palaisvenitien

import com.funlabyrinthe.core.*
import com.funlabyrinthe.mazes.*
import com.funlabyrinthe.mazes.std.*

object PalaisVenitien extends Module

@definition def waterOutside(using Universe) = WaterOutside()

@definition def switch1(using Universe) = Switch1()
@definition def switch2(using Universe) = Switch2()
@definition def button3(using Universe) = Button3()
@definition def switch4(using Universe) = Switch4()
@definition def switch5(using Universe) = Switch5()
@definition def button6(using Universe) = Button6()
@definition def button7(using Universe) = Button7()
@definition def switch8(using Universe) = Switch8()
@definition def switch9(using Universe) = Switch9()
@definition def button10(using Universe) = Button10()
@definition def button11(using Universe) = Button11()
@definition def button12(using Universe) = Button12()
@definition def button13(using Universe) = Button13()
@definition def button14(using Universe) = Button14()
@definition def button15(using Universe) = Button15()

@definition def messageTransporterTemplate(using Universe) = MessageTransporter().asTemplate()

def exchange(map: Map, x: Int, y: Int, z: Int, effect1: Effect, effect2: Effect): Unit =
  if map(x, y, z).effect == effect1 then
    map(x, y, z) += effect2
  else
    map(x, y, z) += effect1

class WaterOutside(using ComponentInit) extends Water {
  override def entered(context: EnteredContext): Unit = {
    import context.*

    player.win()
    player.showMessage("Bravo ! Tu as réussi à sortir du labyrinthe.")
  }
}

class Switch1(using ComponentInit) extends Switch {
  override def execute(context: ExecuteContext): Unit = {
    import context.*

    super.execute(context)
    exchange(map, 9, 19, 0, westArrow, eastArrow)
    exchange(map, 11, 17, 0, westArrow, eastArrow)
    exchange(map, 12, 18, 0, northArrow, southArrow)
    exchange(map, 10, 18, 0, northArrow, southArrow)
    exchange(map, 19, 11, 1, southArrow, westArrow)
  }
}

class Switch2(using ComponentInit) extends Switch {
  override def execute(context: ExecuteContext): Unit = {
    import context.*

    super.execute(context)
    exchange(map, 23, 15, 0, eastArrow, westArrow)
  }
}

class Button3(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)
    map(15, 21, 0) += noEffect
    enabled = false
  }
}

class Switch4(using ComponentInit) extends Switch {
  override def execute(context: ExecuteContext): Unit = {
    import context.*

    super.execute(context)
    exchange(map, 21, 26, 0, westArrow, eastArrow)
    exchange(map, 12, 22, 1, northArrow, southArrow)

    player.showMessageOnce(
        "Accès à une clé d'argent libéré au troisième segment !")
  }
}

class Switch5(using ComponentInit) extends Switch {
  override def execute(context: ExecuteContext): Unit = {
    import context.*

    super.execute(context)
    exchange(map, 25, 17, 1, eastArrow, westArrow)
    exchange(map, 27, 17, 1, westArrow, eastArrow)
    exchange(map, 19, 11, 1, southArrow, westArrow)
  }
}

class Button6(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)
    exchange(map, 1, 8, 0, northArrow, southArrow)
    map(31, 11, 0) += southArrow
    map(33, 11, 0) += southArrow
  }
}

class Button7(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)
    exchange(map, 33, 23, 0, southArrow, noEffect)
    exchange(map, 31, 11, 0, southArrow, eastArrow)
    exchange(map, 33, 11, 0, southArrow, westArrow)
    map(6, 17, 1) += westArrow
    map(11, 19, 1) += westArrow
    map(9, 26, 1) += eastArrow
    map(3, 24, 1) += buoy
    exchange(map, 32, 24, 0, eastArrow, westArrow)
    exchange(map, 19, 11, 1, southArrow, westArrow)
    exchange(map, 24, 14, 0, northArrow, southArrow)
    exchange(map, 25, 15, 0, eastArrow, westArrow)
    exchange(map, 32, 15, 0, eastArrow, westArrow)
    player.showMessage(
        "Bouée apparue au dernier segment dans la zone secrète !")
  }
}

class Switch8(using ComponentInit) extends Switch {
  override def execute(context: ExecuteContext): Unit = {
    import context.*

    super.execute(context)
    exchange(map, 6, 17, 1, eastArrow, westArrow)
    exchange(map, 11, 19, 1, eastArrow, westArrow)
    exchange(map, 9, 26, 1, eastArrow, westArrow)
  }
}

class Switch9(using ComponentInit) extends Switch {
  override def execute(context: ExecuteContext): Unit = {
    import context.*

    super.execute(context)
    exchange(map, 31, 11, 0, southArrow, eastArrow)
    exchange(map, 33, 11, 0, southArrow, westArrow)
    exchange(map, 19, 11, 1, southArrow, westArrow)
  }
}

class Button10(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)

    map(19, 8, 1) += noEffect
    map(24, 13, 1) += northArrow
    map(23, 12, 1) += westArrow
    map(25, 12, 1) += eastArrow
    map(16, 24, 0) += eastArrow
    map(8, 25, 0) += southArrow
    map(8, 18, 0) += noEffect

    enabled = false
    button6.enabled = true

    player.showMessageOnce(
        "Accès libéré à la deuxième clé d'or dans le sixième segment !")
  }
}

class Button11(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)

    exchange(map, 1, 25, 0, northArrow, southArrow)
    exchange(map, 2, 26, 0, eastArrow, westArrow)
    exchange(map, 7, 26, 0, eastArrow, westArrow)
    exchange(map, 9, 26, 0, eastArrow, westArrow)
    exchange(map, 14, 26, 0, eastArrow, westArrow)
    exchange(map, 16, 26, 0, eastArrow, westArrow)
    map(23, 12, 1) += eastArrow
    map(25, 12, 1) += eastArrow
    map(16, 26, 1) += eastArrow
    exchange(map, 19, 11, 1, southArrow, westArrow)

    player.showMessageOnce(
        "Accès libéré à la première clé d'or !")
  }
}

class Button12(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)

    map(16, 5, 1) += eastArrow
    map(15, 10, 1) += northArrow

    player.showMessage("Te voici sur le balcon. Jolie vue, nest-ce pas ?");

    enabled = false
  }
}

class Button13(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)

    exchange(map, 9, 26, 1, eastArrow, westArrow)
    exchange(map, 6, 17, 1, eastArrow, westArrow)
    exchange(map, 11, 19, 1, eastArrow, westArrow)

    map(3, 24, 1) += noTool

    player.showMessage("Bouée disparue de la zone secrète !")
  }
}

class Button14(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)

    map(5, 2, 0) += noEffect
    map(29, 4, 0) += grass

    player.showMessage("Tu es enfin parvenu dans la zone secrète !")

    enabled = false
  }
}

class Button15(using ComponentInit) extends PushButton {
  override def buttonDown(context: EnteredContext): Unit = {
    import context.*

    super.buttonDown(context)

    map(10, 22, 1) += noEffect

    player.showMessage("Accès autorisé à la zone secrète !");

    enabled = false
  }
}

class MessageTransporter(using ComponentInit) extends Transporter {
  var message: String = ""

  @noinspect
  var messageShown: Boolean = false

  override def execute(context: ExecuteContext): Unit = {
    import context.*
    if !messageShown then
      player.showMessage(message)
      messageShown = true
    super.execute(context)
  }
}
