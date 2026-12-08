object Caesar:
  val alphabetUpper = 'A' to 'Z'
  val alphabetLower = 'a' to 'z'
  val positionUpper = alphabetUpper.zipWithIndex.toMap
  val positionLower = alphabetLower.zipWithIndex.toMap

  def encrypt(msg: String, k: Mod26): String =
    msg
      .map(c =>
        positionLower.get(c) match
          case Some(k_in) => alphabetLower((Mod26(k_in) + k).value)
          case _          => c
      )
      .map(c =>
        positionUpper.get(c) match
          case Some(k_in) => alphabetUpper((Mod26(k_in) + k).value)
          case _          => c
      )

  def decrypt(msg: String, k: Mod26): String = encrypt(msg, k.negate)
