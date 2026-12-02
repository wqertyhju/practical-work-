public class ApprovalRouter {
    
    private final long FINANCE_LIMIT = 500_000L;

    // TODO A1: Определить следующую проверку
    public ApprovalRoute route(long amount, boolean urgent, RiskLevel riskLevel, boolean containsPersonalData) {
        
        // 1. Самое строгое правило: персональные данные
        if (containsPersonalData) {
            return ApprovalRoute.SECURITY_REVIEW;
        }
        
        // 2. Высокий риск
        if (riskLevel == RiskLevel.HIGH) {
            return ApprovalRoute.DIRECTOR_REVIEW;
        }
        
        // 3. Финансовый порог (строгое >=)
        if (amount >= FINANCE_LIMIT) {
            return ApprovalRoute.FINANCE_REVIEW;
        }
        
        // 4. Срочная и сумма меньше порога (мягкое правило)
        if (urgent) {
            return ApprovalRoute.FAST_TRACK;
        }
        
        // 5. Во всех остальных случаях
        return ApprovalRoute.STANDARD;
    }
}