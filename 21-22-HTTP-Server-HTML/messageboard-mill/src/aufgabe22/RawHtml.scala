// Programming I — Lecture 22: HTML
// The pages of the Hochschule, built from plain strings: overview, course detail with an SVG chart, upload form.
// Reconstruction of the missing starting point for the Hochschule example – see REKONSTRUKTION.md

package web

import hochschule.*
import scala.compiletime.ops.int

object RawHtml:

  // --- slide: The Page Frame

  def page(title: String, body: String): String =
    s"""<!doctype html>
       |<html lang="en">
       |<head><meta charset="utf-8"><title>$title</title></head>
       |<body>
       |<header><h1>Hochschule</h1>
       |  <nav><a href="/">Courses</a> | <a href="/programs">Programs</a> | <a href="/courses/new">New course</a> | <a href="/programs/new">New program</a></nav>
       |</header>
       |<main>$body</main>
       |</body>
       |</html>""".stripMargin

  // --- slide: The Overview in Scala

  def courseRow(c: Course, program: String): String =
    s"""<tr><td>${c.semester}</td><td><a href="/courses/${c.id}">${c.title}</a></td>
       |<td>$program</td><td>${c.ects}</td></tr>""".stripMargin

  def programRow(p: Program, courseCount: Int, totalECTS: Int): String =
    s"""<tr><td>${p.name}</td><td>${p.title}</td>
       |<td>$courseCount</td><td>${totalECTS}</td></tr>""".stripMargin

  def overview(rows: List[(Course, String)]): String =
    page(
      "Courses",
      s"""<h2>Courses</h2>
         |<table>
         |  <thead><tr><th>Semester</th><th>Course</th><th>Program</th><th>ECTS</th></tr></thead>
         |  <tbody>${rows.map(courseRow).mkString("\n")}</tbody>
         |</table>""".stripMargin
    )

  def programs(rows: List[(Program, Int, Int)]): String =
    page(
      "Programs",
      s"""<h2>Programs</h2>
         |<table>
         |  <thead><tr><th>Name</th><th>Title</th><th>Course Count</th><th>ECTS</th></tr></thead>
         |  <tbody>${rows.map(programRow).mkString("\n")}</tbody>
         |</table>""".stripMargin
    )

  // --- slide: Course Detail

  def detail(c: Course, program: String, all: List[Course]): String =
    val students = c.students.map(s => s"<li>${s.name} (${s.program})</li>").mkString
    val rooms    = c.rooms.map(r => s"<tr><td>${r.name}</td><td>${r.seats}</td></tr>").mkString
    page(
      c.title,
      s"""<article>
         |<h2>${c.title}</h2>
         |<p>${c.semester} · $program · ${c.professor} · ${c.ects} ECTS</p>
         |<section><h3>Students</h3><ul>$students</ul></section>
         |<section><h3>Rooms</h3>
         |<table><thead><tr><th>Room</th><th>Seats</th></tr></thead>
         |<tbody>$rooms</tbody></table></section>
         |<section><h3>Students per course</h3>${sizeSvg(all)}</section>
         |</article>""".stripMargin
    )

  // --- slide: From Numbers to Pixels

  def sizeSvg(courses: List[Course], h: Int = 200, barW: Int = 70, gap: Int = 20): String =
    val w          = courses.size * (barW + gap) + gap
    val most       = courses.map(_.students.size).maxOption.getOrElse(1).max(1)
    val perStudent = h / most
    val bars       = courses.zipWithIndex
      .map { (c, i) =>
        val height = c.students.size * perStudent
        s"""<rect x="${gap + i * (barW + gap)}" y="${h - height}" width="$barW" height="$height" fill="navy"/>"""
      }
      .mkString("\n  ")
    s"""<svg viewBox="0 0 $w $h" width="$w" height="$h">
       |  $bars
       |</svg>""".stripMargin

  // --- slides: A Form with File Upload, The Select Box

  def programForm(): String =
    page(
      "New program",
      s"""<h2>New program</h2>
         |<form method="post" action="/programs">
         |  <label for="name">Name</label>
         |  <input id="name" name="name" required>
         |  <label for="title">Title</label>
         |  <input id="title" name="title" required>
         |  <button type="submit">Save</button>
         |</form>""".stripMargin
    )

  def form(programs: List[Program]): String =
    val options = programs.map(p => s"""<option value="${p.id}">${p.name}</option>""").mkString
    page(
      "New course",
      s"""<h2>New course</h2>
         |<form method="post" action="/courses" enctype="multipart/form-data">
         |  <label for="semester">Semester</label>
         |  <input id="semester" name="semester" required>
         |  <label for="programId">Program</label>
         |  <select id="programId" name="programId">$options</select>
         |  <label for="file">Course file (JSON or CSV)</label>
         |  <input id="file" name="file" type="file" accept=".json,.csv" required>
         |  <button type="submit">Save</button>
         |</form>""".stripMargin
    )
