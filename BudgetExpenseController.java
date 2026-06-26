package com.example.School_feeding_managment_system.Controller;

import com.example.School_feeding_managment_system.Model.BudgetExpense;
import com.example.School_feeding_managment_system.Model.Expense;
import com.example.School_feeding_managment_system.Model.Inventory;
import com.example.School_feeding_managment_system.Service.BudgetExpenseService;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/budget")
public class BudgetExpenseController {

    @Autowired
    private BudgetExpenseService service;

    @PostMapping("/create")
    public BudgetExpense createBudget(
            @RequestParam Double totalBudget,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return service.createBudget(totalBudget, LocalDate.parse(startDate), LocalDate.parse(endDate));
    }

    @PostMapping("/expense")
    public BudgetExpense recordExpense(
            @RequestParam String expenseDate,
            @RequestParam String description,
            @RequestParam Double amount,
            @RequestParam(required = false) String vendor,
            @RequestParam(required = false) Long inventoryId) {
        Inventory inventory = null;
        if (inventoryId != null) {
            inventory = new Inventory();
            inventory.setId(inventoryId);
        }
        return service.recordExpense(LocalDate.parse(expenseDate), description, amount, vendor, inventory);
    }

    @GetMapping
    public List<BudgetExpense> getAllBudgets() {
        return service.getAll();
    }

    @GetMapping("/active")
    public BudgetExpense getActiveBudget(@RequestParam String date) {
        return service.getActiveBudget(LocalDate.parse(date));
    }

    @GetMapping("/{id}")
    public BudgetExpense getBudgetById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/all-expenses")
    public List<Expense> getAllExpenses() {
        List<Expense> all = new ArrayList<>();
        for (BudgetExpense b : service.getAll()) {
            List<Expense> e = b.getExpenses();
            if (e != null) {
                all.addAll(e);
            }
        }
        return all;
    }


    @GetMapping("/{id}/expenses")
    public List<Expense> getExpensesByBudget(@PathVariable Long id) {
        BudgetExpense budget = service.getById(id);
        return budget != null ? budget.getExpenses() : List.of();
    }

    @GetMapping("/report/{id}")
    public ResponseEntity<InputStreamResource> generateReport(@PathVariable Long id) throws Exception {
        BudgetExpense budget = service.getById(id);
        if (budget == null) throw new RuntimeException("Budget not found");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf, PageSize.A4);
        document.setMargins(40, 40, 60, 40);

        try {
            Image bg = new Image(ImageDataFactory.create("src/main/resources/static/report-bg.jpg"));
            bg.scaleAbsolute(PageSize.A4.getWidth(), PageSize.A4.getHeight());
            bg.setFixedPosition(0, 0);
            bg.setOpacity(0.12f);
            document.add(bg);
        } catch (Exception ignored) {}

        document.add(new Paragraph("BUDGET & EXPENSE REPORT")
                .setFontSize(20).setBold().setTextAlignment(TextAlignment.CENTER).setMarginBottom(30));

        document.add(new Paragraph("Period: " + budget.getStartDate() + " to " + budget.getEndDate()));
        document.add(new Paragraph("Total Budget: " + String.format("%,.0f RWF", budget.getTotalBudget())));
        document.add(new Paragraph("Used: " + String.format("%,.0f RWF", budget.getUsedAmount())));
        document.add(new Paragraph("Remaining: " + String.format("%,.0f RWF", budget.getRemainingAmount())));
        document.add(new Paragraph(" ").setMarginBottom(20));

        Table table = new Table(UnitValue.createPercentArray(new float[]{20, 35, 15, 15, 15}));
        table.setWidth(UnitValue.createPercentValue(100));

        String[] headers = {"Date", "Description", "Amount (RWF)", "Vendor", "Stock Link"};
        for (String h : headers) {
            table.addHeaderCell(new Cell()
                    .add(new Paragraph(h).setBold())
                    .setBackgroundColor(ColorConstants.DARK_GRAY)
                    .setFontColor(ColorConstants.WHITE)
                    .setTextAlignment(TextAlignment.CENTER));
        }

        for (Expense e : budget.getExpenses()) {
            table.addCell(new Cell().add(new Paragraph(e.getExpenseDate().toString())));
            table.addCell(new Cell().add(new Paragraph(e.getDescription())));
            table.addCell(new Cell().add(new Paragraph(String.format("%,.0f", e.getAmount()))));
            table.addCell(new Cell().add(new Paragraph(e.getVendor() != null ? e.getVendor() : "N/A")));
            table.addCell(new Cell().add(new Paragraph(e.getInventory() != null ? "Yes (ID: " + e.getInventory().getId() + ")" : "No")));
        }

        document.add(table);
        document.close();

        ByteArrayInputStream in = new ByteArrayInputStream(out.toByteArray());
        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.add("Content-Disposition", "attachment; filename=Budget_Report_" + budget.getStartDate() + ".pdf");

        return ResponseEntity.ok()
                .headers(responseHeaders)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(in));
    }
}