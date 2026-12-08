import spire.algebra.*

case class Mod26 private (value: Int)

extension (x: Mod26)
  def +(y: Mod26)(using group: AdditiveGroup[Mod26]): Mod26 = group.plus(x, y)

extension (x: Mod26)
  def negate(using group: AdditiveGroup[Mod26]): Mod26 = group.negate(x)

object Mod26:
  def apply(value: Int) = new Mod26((math.floorMod(value, 26)))

  given AdditiveGroup[Mod26] with
    def zero: Mod26                     = Mod26(0)
    def plus(x: Mod26, y: Mod26): Mod26 = Mod26((x.value + y.value) % 26)
    def negate(x: Mod26): Mod26         = Mod26(26 - x.value)
