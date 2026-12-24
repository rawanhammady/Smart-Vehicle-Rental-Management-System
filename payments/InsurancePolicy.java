package payments;

public class InsurancePolicy {
    private static double noInsurance;
    private static double packageRegular = 0.25;
    private static double packagePremium = 0.5;

    public static double getPackagePremium() {
        return packagePremium;
    }

    public static double getPackageRegular() {
        return packageRegular;
    }

    public static double insurancePackage(boolean insurance, String pkg) {
        if (!insurance) {
            return 0.0;
        }
        try {
            switch (pkg.trim().toLowerCase()) {
                case "regular":
                    return InsurancePolicy.getPackageRegular();
                case "premium":
                    return InsurancePolicy.getPackagePremium();
                default:
                    return 0.0;
            }
        }
        catch (Throwable e) {
            System.out.println("\nInsurance package not found\n");
            return 0.0;
        }
    }
}
