package stock;

import java.text.DecimalFormat;

/**
 * @author yiting.li
 * @version InnerValue.java, v 0.1 2026-03-18 9:38 PM yiting.li
 */
public class InnerValue {
    static void calGordonGrowth(CompanyModel company) {
        DecimalFormat df = new DecimalFormat("#.##");

        double totalPVOfStage1 = 0;
        double currentYearOE = company.currentCash / company.stockCount;

        System.out.println("=== 第一阶段：高速增长期 (前 " + company.highGrowthYearCount + " 年) ===");

        for (int t = 1; t <= company.highGrowthYearCount; t++) {
            // 计算当年 OE
            currentYearOE *= (1 + company.highGrowthRate);
            // 计算现值 (Present Value)
            double pv = currentYearOE / Math.pow((1 + company.discountRate), t);
            totalPVOfStage1 += pv;

            System.out.println("第 " + t + " 年 | 预估 OE: " + df.format(currentYearOE) +
                    " | 折现现值: " + df.format(pv));
        }

        // 公式: TV = [OE_n * (1 + g)] / (r - g)
        double terminalValue = (currentYearOE * (1 + company.terminalGrowthRate)) / (company.discountRate - company.terminalGrowthRate);

        // 将终值折现到今天
        double pvOfTerminalValue = terminalValue / Math.pow((1 + company.discountRate), company.highGrowthYearCount);

        // --- 汇总 ---
        double intrinsicValue = totalPVOfStage1 + pvOfTerminalValue;

        System.out.println("\n=== 第二阶段：永续增长期 ===");
        System.out.println("第 5 年末终值 (TV): " + df.format(terminalValue));
        System.out.println("终值折现到当前的现值: " + df.format(pvOfTerminalValue));

        System.out.println("\n=== 最终估值结果 ===");
        System.out.println("每股内在价值 (Intrinsic Value): $" + df.format(intrinsicValue));
        System.out.println("-----------------------------------");
    }

    public static void main(String[] args) {
        // google
        //calGordonGrowth(new CompanyModel(909.02, 5, 0.08, 0.02, 0.085, 121));
        // msft
        // calGordonGrowth(new CompanyModel(608.5, 5, 0.10, 0.02, 0.085, 74.12));
        // coca cola
        //cal(new CompanyModel(128.1, 5, 0.012, 0.02, 0.063, 44));
        // bilibili
        //cal(new CompanyModel(2.56, 5, 0.12, 0.035, 0.092, 4.15));
        // apple
        //calGordonGrowth(new CompanyModel(1110, 5, 0.1, 0.04, 0.082, 147));
        // nee
        //cal(new CompanyModel(0.5, 5, 0.37, 0.02, 0.1, 2.32));
        // visa
        calGordonGrowth(new CompanyModel(200, 5, 0.1, 0.05, 0.085, 19.65));
    }

    static class CompanyModel {
        // 现金流
        double currentCash;
        // 分段式计算-高速增长时长-年
        int    highGrowthYearCount;
        // 分段式-高速增长率
        double highGrowthRate;
        // 分段式-永续增长率
        double terminalGrowthRate;
        // 折现率（未来的钱折算成今天价值的利率））
        double discountRate;
        // 股票数
        double stockCount;

        public CompanyModel(double currentCash, int highGrowthYearCount, double highGrowthRate, double terminalGrowthRate,
                             double discountRate,
                             double stockCount) {
            this.currentCash = currentCash;
            this.highGrowthYearCount = highGrowthYearCount;
            this.highGrowthRate = highGrowthRate;
            this.terminalGrowthRate = terminalGrowthRate;
            this.discountRate = discountRate;
            this.stockCount = stockCount;
        }
    }
}
