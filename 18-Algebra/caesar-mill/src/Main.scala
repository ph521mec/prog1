@main def main(): Unit =

  val original: String  = "Guten Tag das ist ein Verschlüsselungstest!"
  val encrypted: String = Caesar.encrypt(original, Mod26(1))
  val decrypted: String = Caesar.decrypt(encrypted, Mod26(1))

  println("Das Original lautet: " + original)
  println("      Verschlüsselt: " + encrypted)
  println("      Entschlüsselt: " + decrypted)
