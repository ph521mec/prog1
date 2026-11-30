import hochschule.*

@main def main() =
  println(Hochschule.name)

  println("\nStudenten:")
  for student <- Hochschule.studenten do
    println(s"${student.vorname} ${student.nachname} (${student.matrikelnummer}, ${student.studiengang}, Semester ${student.semester}) ${student.email}")

  println("\nBelegungen:")
  for (kurs, raum) <- Hochschule.belegungen do
    println(f"${kurs.titel}: ${raum.gebaeude}-${raum.nummer}%03d, ${kurs.dozent.vorname} ${kurs.dozent.nachname} (${kurs.dozent.email})")
