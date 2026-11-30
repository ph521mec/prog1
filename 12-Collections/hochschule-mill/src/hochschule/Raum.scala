package hochschule

enum Gebaeude:
  case O, F, G

case class Raum(
    gebaeude: Gebaeude,
    nummer: Int
)
