package com.indivaragroup;

import com.indivaragroup.caclucation.identity.Registration;
import com.indivaragroup.caclucation.students.GradeReport;
import com.indivaragroup.house_floor.dto.CeramicDto;
import com.indivaragroup.house_floor.logic.CeramicLogic;
import com.indivaragroup.conversion.chardetail.CharConversion;
import com.indivaragroup.conversion.number.NumberConversion;
import com.indivaragroup.movie.logic.MovieLogic;
import com.indivaragroup.datatype.primitive.TypeDataNonPrimitive;
import com.indivaragroup.datatype.array.TypeDataArray;


import com.indivaragroup.todoactivity.constant.TaskStatus;
import com.indivaragroup.todoactivity.dto.SubTaskDto;
import com.indivaragroup.todoactivity.dto.TaskDto;
import com.indivaragroup.todoactivity.logic.PerformanceLogic;
import com.indivaragroup.todoactivity.logic.ProgressLogic;
import com.indivaragroup.todoactivity.logic.WorkloadLogic;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
         // 1. KERAMIK
        CeramicDto keramikKu = new CeramicDto();
        keramikKu.setNamaCeramic("MARMER");
        keramikKu.setTypeCeramic("BATU");

        CeramicLogic mesinKeramik = new CeramicLogic();
        mesinKeramik.showCeramic(keramikKu);

        // 2. REGISTRATION
        Registration reg = new Registration();
        reg.prosesKtp();

        // 3. SCORING STUDENTS
        GradeReport rapot = new GradeReport();
        rapot.prosesPenilaian();

        // 4. NARROWING
        NumberConversion konversi = new NumberConversion();
        konversi.contohKonversi();

        CharConversion konversiChar = new CharConversion();
        konversiChar.charKonversi();

        // 5. PRIMITIF
        TypeDataNonPrimitive tipeDataNon = new TypeDataNonPrimitive();
        tipeDataNon.getTypeDataNonPrimitive();

        // 6. TIPE DATA ARRAY
        TypeDataArray arrayDalam = new TypeDataArray();
        arrayDalam.arrayDalamArray();


        // 7. FAVORIT VIDEO
        MovieLogic mesinMovie = new MovieLogic();
        mesinMovie.filterKodeAktorRemu();

        System.out.println("=== SISTEM TO-DO LIST ENTERPRISE ===");

        // A. Buat Data Task Dinamis (Hardcode)
        // Task 1: Selesai (Business Rule 1 & 5 -> Done = 100%)
        TaskDto taskBackend = new TaskDto(
                "TSK-01", "Sistem Internal", "BELAJAR AJA", "Membuat endpoint REST API",
                "EDI", "High", TaskStatus.DONE,
                LocalDate.of(2026, 5, 1), LocalDate.of(2026, 5, 10),
                8, 10, 40
        );

        // Task 2: Masih Dikerjakan (Buat ngetes Workload)
        TaskDto taskFrontend = new TaskDto(
                "TSK-02", "Sistem Internal", "MENDESAIN UI", "Membuat tampilan dashboard admin",
                "EDI", "Medium", TaskStatus.IN_PROGRESS,
                LocalDate.of(2026, 5, 5), LocalDate.of(2026, 5, 15),
                6, 2, 30
        );

        // Task 3: Dibatalkan (Business Rule 3 -> Cancelled tidak dihitung)
        TaskDto taskTesting = new TaskDto(
                "TSK-03", "Sistem Internal", "Testing", "Melakukan QA dan Unit Test",
                "Siti", "Critical", TaskStatus.CANCELLED,
                LocalDate.of(2026, 5, 16), LocalDate.of(2026, 5, 20),
                4, 0, 30
        );

        // B. Buat simulasi 10 SubTask untuk Backend API (6 Done, 4 Belum)
        for (int i = 0; i < 6; i++) {
            taskBackend.addSubtask(new SubTaskDto("Subtask Selesai", true));
        }
        for (int i = 0; i < 4; i++) {
            taskBackend.addSubtask(new SubTaskDto("Subtask Belum", false));
        }

        // C. Gabungkan semua Task ke ArrayList Project
        ArrayList<TaskDto> projectTasks = new ArrayList<>();
        projectTasks.add(taskBackend);
        projectTasks.add(taskFrontend);
        projectTasks.add(taskTesting);

        ProgressLogic progressLogic = new ProgressLogic();
        WorkloadLogic workloadLogic = new WorkloadLogic();
        PerformanceLogic performanceLogic = new PerformanceLogic();

        System.out.println("\n--- RINCIAN PEKERJAAN PER TASK ---");

        for (TaskDto task : projectTasks) {
            String slaStatus = "On Track";
            LocalDate hariIni = LocalDate.now();

            // 1. Logika SLA
            if (task.getStatus() == TaskStatus.CANCELLED) {
                slaStatus = "N/A (Batal)";
            } else if (task.getStatus() == TaskStatus.DONE) {
                slaStatus = "COMPLETED";
            } else if (hariIni.isAfter(task.getDueDate())) {
                long hariTelat = ChronoUnit.DAYS.between(task.getDueDate(), hariIni);
                slaStatus = "OVERDUE (Terlambat " + hariTelat + " hari)";
            }

            // 2. Logika Workload per Task (Hanya dihitung jika statusnya aktif)
            String infoWorkload = "0.0 jam (Tidak Aktif)";
            if (task.getStatus() == TaskStatus.OPEN || task.getStatus() == TaskStatus.IN_PROGRESS || task.getStatus() == TaskStatus.READY_REVIEW) {
                infoWorkload = task.getEstimatedHour() + " jam (Aktif)";
            }

            // 3. Cetak Output per Task
            System.out.println("- " + task.getTitle() + " (PIC: " + task.getAssignee() + ")");
            System.out.println("  Status        : " + task.getStatus());
            System.out.println("  Progress Task : " + progressLogic.hitungProgressStatus(task) + "%");
            System.out.println("  SLA           : " + slaStatus);
            System.out.println("  Workload      : " + infoWorkload);

            // 4. Tampilkan Performance hanya jika task sudah mulai dikerjakan (Actual Hour > 0)
            if (task.getActualHour() > 0) {
                System.out.println("  Variance      : " + performanceLogic.hitungVariance(task) + " jam");
                // Menggunakan String.format untuk membulatkan angka desimal
                System.out.println("  Produktivitas : " + String.format("%.0f", performanceLogic.hitungProduktivitas(task)) + "%");
            }
            System.out.println();
        }

        // Bagian Ringkasan Total (Tetap dipertahankan untuk kebutuhan Project Manager)
        System.out.println("--- RINGKASAN PROJECT ---");
        // String.format("%.2f") digunakan agar angkanya rapi menjadi 2 angka di belakang koma (55.00%)
        System.out.println("Progress Total Project : " + String.format("%.2f", progressLogic.hitungProgressProject(projectTasks)) + "%");
        System.out.println("Workload Aktif Total   : " + workloadLogic.hitungWorkload(projectTasks, "EDI") + " jam (Atas nama EDI)");
        System.out.println("==================================");
    }
}