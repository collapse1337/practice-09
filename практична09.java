package semester1.practice09;

import java.util.Arrays;
import java.util.Locale;

public class Practice09 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // 1
        {
            ImmutableGeoPoint p1 = new ImmutableGeoPoint(50.4501, 30.5234);
            ImmutableGeoPoint p2 = p1.shift(-1.2, 2.5);
            ImmutableGeoPoint clamped = new ImmutableGeoPoint(150.0, -250.0);
            System.out.println(p1);
            System.out.println(p2);
            System.out.println(clamped);
        }

        // 2
        {
            double[] raw = {10.5, 20.0, 30.5};
            LabMeasurement lab = new LabMeasurement("Exp-1", raw);
            raw[0] = 999.0;
            double[] readBack = lab.getSamples();
            readBack[1] = -888.0;
            System.out.println("raw: " + Arrays.toString(raw));
            System.out.println("readBack: " + Arrays.toString(readBack));
            System.out.println("lab internal: " + Arrays.toString(lab.getSamples()));
        }

        // 3
        {
            CryptoVault vault = new CryptoVault("bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh", "apple banana cherry", 2.5);
            System.out.println("Send locked: " + vault.sendBtc(0.5, "bc1qdest"));
            System.out.println("Unlock wrong: " + vault.unlock("wrong"));
            System.out.println("Unlock right: " + vault.unlock("apple banana cherry"));
            System.out.println("Send unlocked: " + vault.sendBtc(0.5, "bc1qdest"));
            vault.lock();
            System.out.println(vault);
        }

        // 4
        {
            ClosedInterval i1 = new ClosedInterval(10.0, 2.0);
            ClosedInterval i2 = new ClosedInterval(5.0, 12.0);
            System.out.println(i1);
            System.out.println(i2);
            System.out.println("Overlaps: " + i1.overlaps(i2));
            i1.resize(20.0, 1.0);
            System.out.println(i1);
        }

        // 5
        {
            RgbColor c1 = new RgbColor(300, -10, 128);
            RgbColor c2 = new RgbColor(50, 100, 150);
            System.out.println(c1 + " -> " + c1.toHex());
            System.out.println("Invert: " + c2.invert());
            System.out.println("Mix: " + c1.mixWith(c2));
        }

        // 6
        {
            HighSecuritySafe safe = new HighSecuritySafe(4321, 5000.0);
            System.out.println("Take wrong 1: " + safe.takeCash(1111, 500.0));
            System.out.println("Take wrong 2: " + safe.takeCash(2222, 500.0));
            System.out.println("Put right: " + safe.putCash(4321, 1000.0));
            System.out.println("Take wrong 3: " + safe.takeCash(9999, 500.0));
            System.out.println("Take wrong 4 (blocked): " + safe.takeCash(4321, 500.0));
        }

        // 7
        {
            EncapsulatedPolynomial poly = new EncapsulatedPolynomial(new double[]{2.0, -3.0, 1.5});
            System.out.println(poly + ", deg=" + poly.getDegree() + ", P(2)=" + poly.evaluate(2.0));
        }

        // 8
        {
            MedicalRecord rec = new MedicalRecord("PAT-01", "Олена Коваль", 2, true, new String[]{"Пеніцилін", "Арахіс"});
            System.out.println(rec);
            System.out.println("Allergy to penicillin: " + rec.hasAllergyTo("пеніцилін"));
            System.out.println("Allergies copy: " + Arrays.toString(rec.getAllergies()));
        }

        // 9
        {
            CompositeCircle circle = new CompositeCircle(0.0, 0.0, 5.0);
            System.out.println(circle);
            System.out.println("Contains (3,4): " + circle.containsPoint(new Point2D(3.0, 4.0)));
            System.out.println("Contains (5,5): " + circle.containsPoint(new Point2D(5.0, 5.0)));
        }

        // 10
        {
            Engine eng = new Engine("Petrol", 2000);
            Automobile auto = new Automobile("Sedan X", eng);
            auto.accelerate(60);
            eng.start();
            auto.accelerate(60);
            System.out.println(auto);
        }

        // 11
        {
            SmartDevice phone = new SmartDevice(4500, 80, 6.5, 85);
            phone.watchVideo(30);
            System.out.println(phone);
        }

        // 12
        {
            Point2D a = new Point2D(1.0, 2.0);
            Point2D b = new Point2D(4.0, 6.0);
            LineSegment seg = new LineSegment(a, b);
            System.out.println(seg + ", len=" + seg.getLength() + ", mid=" + seg.getMidpoint());
        }

        // 13
        {
            BankAccount familyAcc = new BankAccount("UA123456", 5000.0);
            PlasticCard card1 = new PlasticCard("41490001", "12/28", familyAcc);
            PlasticCard card2 = new PlasticCard("41490002", "12/28", familyAcc);
            System.out.println("Pay card1: " + card1.payAtTerminal(1200.0));
            System.out.println("Pay card2: " + card2.payAtTerminal(2000.0));
            System.out.println(familyAcc);
        }

        // 14
        {
            WeaponItem sword = new WeaponItem("Steel Sword", 25, 20);
            HeroCharacter hero = new HeroCharacter("Arthas", 40);
            System.out.println("Attack unarmed: " + hero.attack());
            hero.equip(sword);
            System.out.println("Attack armed 1: " + hero.attack());
            System.out.println("Attack armed 2: " + hero.attack());
            System.out.println("Attack armed 3 (broken): " + hero.attack());
            hero.unequip();
            System.out.println("Attack unequipped: " + hero.attack());
        }

        // 15
        {
            ParcelOrder order = new ParcelOrder("ORD-77", 3.5, new DeliveryAddress("Київ", "Хрещатик", 12));
            System.out.println(order);
            System.out.println("Change before ship: " + order.changeDestination(new DeliveryAddress("Львів", "Дорошенка", 5)));
            order.markAsShipped();
            System.out.println("Change after ship: " + order.changeDestination(new DeliveryAddress("Одеса", "Дерибасівська", 1)));
            System.out.println(order);
        }

        // 16
        {
            TemperatureSensor sensor = new TemperatureSensor(18.0);
            HeatingUnit heater = new HeatingUnit(2.5);
            ClimateController ctrl = new ClimateController(sensor, heater, 21.0);
            ctrl.regulate();
            System.out.println(ctrl);
            sensor.setCurrentTemp(21.5);
            ctrl.regulate();
            System.out.println(ctrl);
        }

        // 17
        {
            Polyline line = new Polyline(10);
            line.addVertex(0, 0);
            line.addVertex(3, 0);
            line.addVertex(3, 4);
            System.out.println("Length: " + line.getTotalLength() + ", Closed perimeter: " + line.getClosedPerimeter());
        }

        // 18
        {
            ShoppingOrder order = new ShoppingOrder(10);
            order.addItem("Миша", 750.0, 1);
            order.addItem("Миша", 750.0, 2);
            order.addItem("Килимок", 300.0, 1);
            System.out.println(order);
        }

        // 19
        {
            Bookshelf shelf = new Bookshelf("Sci-Fi", 5);
            shelf.putBook(new BookItem("Dune", "Frank Herbert", 688));
            shelf.putBook(new BookItem("Foundation", "Isaac Asimov", 255));
            System.out.println("Longest: " + shelf.findLongestBook() + ", Total pages: " + shelf.getTotalPagesOnShelf());
        }

        // 20
        {
            Playlist pl = new Playlist("Chill", 5);
            pl.addTrack(new AudioTrack("Track One", "Artist A", 195));
            pl.addTrack(new AudioTrack("Track Two", "Artist B", 220));
            System.out.println(pl);
        }

        // 21
        {
            DataCenterCluster cluster = new DataCenterCluster("EU-Central", 3);
            cluster.addNode(new ServerNode("10.0.0.1", 64, 40, true));
            cluster.addNode(new ServerNode("10.0.0.2", 128, 32, true));
            System.out.println("Deploy 32GB: " + cluster.deployContainer(32));
            System.out.println("Deploy 80GB: " + cluster.deployContainer(80));
        }

        // 22
        {
            UniversityCourse course = new UniversityCourse("OOP", 4);
            course.addModule(new CourseModule("Encapsulation", 15, 15, 50.0));
            course.addModule(new CourseModule("Composition & Abstract", 15, 15, 50.0));
            System.out.println("ECTS: " + course.getTotalEcts() + ", Sum is 100: " + course.isMaxScoreSum100());
        }

        // 23
        {
            PassengerTrain train = new PassengerTrain("Kyiv - Lviv", 4);
            train.attachCarriage(new TrainCarriage(1, "Купе", 36, 10));
            train.attachCarriage(new TrainCarriage(2, "Плацкарт", 54, 20));
            System.out.println("Booked in #1: " + train.bookTicketsInCarriage(1, 5) + ", Free seats: " + train.getTotalFreeSeats());
        }

        // 24
        {
            EquationSystem sys = new EquationSystem(5);
            sys.addEquation(new LinearEquation(1, 1, 5));
            sys.addEquation(new LinearEquation(2, -1, 1));
            System.out.println("Check (2, 3): " + sys.checkSolution(2.0, 3.0));
            System.out.println("Check (1, 1): " + sys.checkSolution(1.0, 1.0));
        }

        // 25
        {
            AbstractShape s1 = new CircleShape("Синій", 4.0);
            AbstractShape s2 = new RectangleShape("Червоний", 3.0, 6.0);
            System.out.println(s1);
            System.out.println(s2);
        }

        // 26
        {
            SolarPowerPlant solar = new SolarPowerPlant("Helios-1", 100.0, 0.8);
            WindPowerPlant wind = new WindPowerPlant("Breeze-2", 80.0, 12.0);
            System.out.printf("Solar daily profit: %.2f%n", solar.calculateDailyProfit(3500.0));
            System.out.printf("Wind daily profit: %.2f%n", wind.calculateDailyProfit(3500.0));
        }

        // 27
        {
            SalariedEmployee emp1 = new SalariedEmployee(1, "Ігор", 40000.0, 5000.0);
            HourlyContractor emp2 = new HourlyContractor(2, "Марія", 170, 200.0);
            System.out.printf("Salaried net: %.2f%n", emp1.calculateNetSalary());
            System.out.printf("Hourly net: %.2f%n", emp2.calculateNetSalary());
        }

        // 28
        {
            HarmonicSequence harm = new HarmonicSequence("Harmonic");
            SquareNumbersSequence sq = new SquareNumbersSequence("Squares");
            System.out.printf("Harmonic sum(5): %.4f%n", harm.sumFirstN(5));
            System.out.printf("Squares sum(5): %.2f%n", sq.sumFirstN(5));
        }

        // 29
        {
            DomesticTransfer dom = new DomesticTransfer("TX-1", 1000.0);
            CryptoTransfer cryp = new CryptoTransfer("TX-2", 5000.0, 45.0);
            System.out.printf("Domestic debit: %.2f%n", dom.getTotalDebit());
            System.out.printf("Crypto debit: %.2f%n", cryp.getTotalDebit());
        }

        // 30
        {
            Solid3D sphere = new Sphere3D("Gold", 19300.0, 0.1);
            Solid3D cyl = new Cylinder3D("Steel", 7850.0, 0.2, 0.5);
            System.out.printf("Sphere mass: %.4f kg%n", sphere.getMassKg());
            System.out.printf("Cylinder mass: %.4f kg%n", cyl.getMassKg());
        }

        // 31
        {
            PressureSensor ps = new PressureSensor("Boiler", 1.0, 6.0, 1.05);
            RadiationSensor rs = new RadiationSensor("LabRoom", 0.0, 0.30);
            ps.setRawPressure(5.5);
            rs.setDoseRate(0.45);
            System.out.println("Pressure alarm: " + ps.isAlarmTriggered() + " (" + ps.readValue() + " " + ps.getUnit() + ")");
            System.out.println("Radiation alarm: " + rs.isAlarmTriggered() + " (" + rs.readValue() + " " + rs.getUnit() + ")");
        }

        // 32
        {
            ZipCompressor zip = new ZipCompressor();
            UltraLzmaCompressor lzma = new UltraLzmaCompressor();
            System.out.printf("ZIP ratio: %.2f%%%n", zip.getCompressionRatio(10000));
            System.out.printf("LZMA ratio: %.2f%%%n", lzma.getCompressionRatio(10000));
        }

        // 33
        {
            DesktopPC pc = new DesktopPC("GamingRig", 750, 5);
            pc.addPart(new ProcessorPart("CPU-X", 12000, 125));
            pc.addPart(new VideoCardPart("GPU-Y", 25000, 320));
            System.out.println("PSU stable (with 20% margin): " + pc.isPsuStableWithMargin());
        }

        // 34
        {
            Spacecraft ship = new Spacecraft("Vanguard", 50.0, 4);
            ship.addThruster(new ChemicalThruster("CH-1", 400.0, 12.0));
            ship.addThruster(new IonThruster("ION-1", 50.0, 0.2));
            System.out.printf("Total thrust: %.2f kN, Accel: %.4f m/s^2%n", ship.getTotalThrustKn(), ship.getInitialAcceleration());
        }

        // 35
        {
            LandPlot plot = new LandPlot(1000.0, 10);
            System.out.println("Add house: " + plot.addStructure(new RectangleShape("Сірий", 20.0, 15.0)));
            System.out.println("Add pool: " + plot.addStructure(new CircleShape("Блакитний", 10.0)));
            System.out.printf("Free green area: %.2f m^2%n", plot.getFreeGreenArea());
        }

        // 36
        {
            InvestmentPortfolio port = new InvestmentPortfolio("Тарас", 5);
            port.addAsset(new GovernmentBond("OVDP-1", 50000.0, 0.155));
            port.addAsset(new DividendStock("DIV-A", 50000.0, 0.08, 0.06, 0.195));
            System.out.printf("Total value: %.2f, Annual return: %.2f%n", port.getTotalInvested(), port.getTotalAnnualReturn());
        }

        // 37
        {
            RaidParty party = new RaidParty("NightWatch", 5);
            party.addMember(new TankWarrior("Grom", 500, 80));
            party.addMember(new ArcaneMage("Lyra", 220, 140));
            System.out.println("Ready for raid (diff 300): " + party.isReadyForRaid(300));
        }

        // 38
        {
            RadiationSensor rad = new RadiationSensor("ReactorZone", 0.0, 0.30);
            rad.setDoseRate(0.50);
            SmartLab lab = new SmartLab("Lab-1", 3);
            lab.addSensor(rad);
            lab.runDiagnostics();
        }

        // 39
        {
            SignalProcessor proc = new SignalProcessor(3);
            proc.addFilter(new AmplifierFilter(2.0));
            proc.addFilter(new ClippingFilter(5.0));
            double[] input = {1.0, 2.0, 3.0, 4.0};
            double[] out = proc.process(input);
            System.out.println("Input unchanged: " + Arrays.toString(input));
            System.out.println("Processed: " + Arrays.toString(out));
        }

        // 40
        {
            System.out.println("Practice09 all tasks executed.");
        }
    }
}

// 1
final class ImmutableGeoPoint {
    private final double latitude;
    private final double longitude;

    public ImmutableGeoPoint(double latitude, double longitude) {
        this.latitude = Math.max(-90.0, Math.min(90.0, latitude));
        this.longitude = Math.max(-180.0, Math.min(180.0, longitude));
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public ImmutableGeoPoint shift(double dLat, double dLon) {
        return new ImmutableGeoPoint(this.latitude + dLat, this.longitude + dLon);
    }

    @Override
    public String toString() {
        return String.format("(%.4f, %.4f)", latitude, longitude);
    }
}

// 2
class LabMeasurement {
    private final String experimentName;
    private final double[] samples;

    public LabMeasurement(String experimentName, double[] samples) {
        this.experimentName = experimentName;
        this.samples = (samples == null) ? new double[0] : Arrays.copyOf(samples, samples.length);
    }

    public String getExperimentName() {
        return experimentName;
    }

    public double[] getSamples() {
        return Arrays.copyOf(this.samples, this.samples.length);
    }
}

// 3
class CryptoVault {
    private final String walletAddress;
    private String secretRecoveryPhrase;
    private double btcBalance;
    private boolean locked;

    public CryptoVault(String walletAddress, String secretRecoveryPhrase, double initialBalance) {
        this.walletAddress = walletAddress;
        this.secretRecoveryPhrase = secretRecoveryPhrase;
        this.btcBalance = Math.max(0.0, initialBalance);
        this.locked = true;
    }

    public boolean unlock(String phrase) {
        if (secretRecoveryPhrase != null && secretRecoveryPhrase.equals(phrase)) {
            this.locked = false;
            return true;
        }
        return false;
    }

    public void lock() {
        this.locked = true;
    }

    public boolean sendBtc(double amount, String destination) {
        if (locked || destination == null || destination.isBlank() || amount <= 0.0 || btcBalance < amount) {
            return false;
        }
        btcBalance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Vault[%s, locked=%s, balance=%.4f BTC]", walletAddress, locked, btcBalance);
    }
}

// 4
class ClosedInterval {
    private double start;
    private double end;

    public ClosedInterval(double start, double end) {
        resize(start, end);
    }

    public void resize(double newStart, double newEnd) {
        if (newStart > newEnd) {
            this.start = newEnd;
            this.end = newStart;
        } else {
            this.start = newStart;
            this.end = newEnd;
        }
    }

    public double getStart() {
        return start;
    }

    public double getEnd() {
        return end;
    }

    public double getLength() {
        return end - start;
    }

    public double getMidpoint() {
        return (start + end) / 2.0;
    }

    public boolean overlaps(ClosedInterval other) {
        if (other == null) return false;
        return this.start <= other.end && other.start <= this.end;
    }

    @Override
    public String toString() {
        return String.format("[%.2f; %.2f] (центр: %.2f, довжина: %.2f)", start, end, getMidpoint(), getLength());
    }
}

// 5
final class RgbColor {
    private final int red;
    private final int green;
    private final int blue;

    public RgbColor(int red, int green, int blue) {
        this.red = clamp(red);
        this.green = clamp(green);
        this.blue = clamp(blue);
    }

    private static int clamp(int val) {
        return Math.max(0, Math.min(255, val));
    }

    public String toHex() {
        return String.format("#%02X%02X%02X", red, green, blue);
    }

    public RgbColor invert() {
        return new RgbColor(255 - red, 255 - green, 255 - blue);
    }

    public RgbColor mixWith(RgbColor other) {
        if (other == null) return this;
        return new RgbColor((this.red + other.red) / 2, (this.green + other.green) / 2, (this.blue + other.blue) / 2);
    }

    @Override
    public String toString() {
        return String.format("RGB(%d, %d, %d)", red, green, blue);
    }
}

// 6
class HighSecuritySafe {
    private int pinCode;
    private double storedCash;
    private int failedAttempts;
    private boolean permanentlyBlocked;

    public HighSecuritySafe(int pinCode, double initialCash) {
        this.pinCode = pinCode;
        this.storedCash = Math.max(0.0, initialCash);
        this.failedAttempts = 0;
        this.permanentlyBlocked = false;
    }

    private boolean checkAccess(int enteredPin) {
        if (permanentlyBlocked) {
            return false;
        }
        if (enteredPin != pinCode) {
            failedAttempts++;
            if (failedAttempts >= 3) {
                permanentlyBlocked = true;
            }
            return false;
        }
        failedAttempts = 0;
        return true;
    }

    public boolean putCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0.0) {
            return false;
        }
        storedCash += amount;
        return true;
    }

    public boolean takeCash(int pin, double amount) {
        if (!checkAccess(pin) || amount <= 0.0 || storedCash < amount) {
            return false;
        }
        storedCash -= amount;
        return true;
    }
}

// 7
class EncapsulatedPolynomial {
    private final double[] coeffs;

    public EncapsulatedPolynomial(double[] coeffs) {
        this.coeffs = (coeffs == null || coeffs.length == 0)
                ? new double[]{0.0}
                : Arrays.copyOf(coeffs, coeffs.length);
    }

    public int getDegree() {
        return coeffs.length - 1;
    }

    public double getCoefficient(int power) {
        if (power < 0 || power >= coeffs.length) {
            return 0.0;
        }
        return coeffs[power];
    }

    public double evaluate(double x) {
        double res = 0.0;
        for (int i = coeffs.length - 1; i >= 0; i--) {
            res = res * x + coeffs[i];
        }
        return res;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("P(x) = ");
        for (int i = 0; i < coeffs.length; i++) {
            if (i > 0) sb.append(" + ");
            sb.append(coeffs[i]);
            if (i == 1) sb.append("*x");
            else if (i > 1) sb.append("*x^").append(i);
        }
        return sb.toString();
    }
}

// 8
class MedicalRecord {
    private final String patientId;
    private String fullName;
    private int bloodGroup;
    private boolean rhPositive;
    private final String[] allergies;

    public MedicalRecord(String patientId, String fullName, int bloodGroup, boolean rhPositive, String[] allergies) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.bloodGroup = (bloodGroup >= 1 && bloodGroup <= 4) ? bloodGroup : 1;
        this.rhPositive = rhPositive;
        this.allergies = (allergies == null) ? new String[0] : Arrays.copyOf(allergies, allergies.length);
    }

    public String[] getAllergies() {
        return Arrays.copyOf(this.allergies, this.allergies.length);
    }

    public boolean hasAllergyTo(String substance) {
        if (substance == null) return false;
        for (String a : allergies) {
            if (a != null && a.equalsIgnoreCase(substance)) {
                return true;
            }
        }
        return false;
    }

    private String formatBloodGroup() {
        String[] roman = {"", "I (O)", "II (A)", "III (B)", "IV (AB)"};
        return roman[bloodGroup] + (rhPositive ? " Rh+" : " Rh-");
    }

    @Override
    public String toString() {
        return String.format("Patient[%s, %s, %s, allergies=%s]", patientId, fullName, formatBloodGroup(), Arrays.toString(allergies));
    }
}

// 9, 12
class Point2D {
    private final double x;
    private final double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distanceTo(Point2D other) {
        if (other == null) return 0.0;
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return String.format("(%.2f; %.2f)", x, y);
    }
}

class CompositeCircle {
    private final Point2D center;
    private double radius;

    public CompositeCircle(double centerX, double centerY, double radius) {
        this.center = new Point2D(centerX, centerY);
        this.radius = Math.max(0.0, radius);
    }

    public boolean containsPoint(Point2D p) {
        if (p == null) return false;
        return center.distanceTo(p) <= radius;
    }

    @Override
    public String toString() {
        return String.format("Circle[center=%s, r=%.2f]", center, radius);
    }
}

// 10
class Engine {
    private final String fuelType;
    private final int volumeCc;
    private int rpm;
    private boolean started;

    public Engine(String fuelType, int volumeCc) {
        this.fuelType = fuelType;
        this.volumeCc = Math.max(50, volumeCc);
        this.rpm = 0;
        this.started = false;
    }

    public void start() {
        this.started = true;
        this.rpm = 800;
    }

    public void stop() {
        this.started = false;
        this.rpm = 0;
    }

    public boolean isStarted() {
        return started;
    }

    public void setRpm(int rpm) {
        if (started) {
            this.rpm = Math.max(800, rpm);
        }
    }

    @Override
    public String toString() {
        return String.format("Engine[%s, %dcc, rpm=%d, started=%s]", fuelType, volumeCc, rpm, started);
    }
}

class Automobile {
    private final String model;
    private double speed;
    private final Engine engine;

    public Automobile(String model, Engine engine) {
        this.model = model;
        this.engine = (engine != null) ? engine : new Engine("Petrol", 1600);
        this.speed = 0.0;
    }

    public void accelerate(double deltaSpeed) {
        if (!engine.isStarted()) {
            return;
        }
        if (deltaSpeed > 0) {
            speed += deltaSpeed;
            engine.setRpm((int) (1000 + speed * 35));
        }
    }

    @Override
    public String toString() {
        return String.format("Automobile[%s, speed=%.1f, %s]", model, speed, engine);
    }
}

// 11
class Battery {
    private final int capacityMah;
    private int chargePercent;

    public Battery(int capacityMah, int chargePercent) {
        this.capacityMah = Math.max(500, capacityMah);
        this.chargePercent = Math.max(0, Math.min(100, chargePercent));
    }

    public int getChargePercent() {
        return chargePercent;
    }

    public void drain(int percent) {
        if (percent > 0) {
            chargePercent = Math.max(0, chargePercent - percent);
        }
    }

    public void charge(int percent) {
        if (percent > 0) {
            chargePercent = Math.min(100, chargePercent + percent);
        }
    }

    @Override
    public String toString() {
        return String.format("Battery[%dmAh, %d%%]", capacityMah, chargePercent);
    }
}

class Display {
    private final double diagonalInches;
    private int brightnessPercent;

    public Display(double diagonalInches, int brightnessPercent) {
        this.diagonalInches = Math.max(1.0, diagonalInches);
        this.brightnessPercent = Math.max(10, Math.min(100, brightnessPercent));
    }

    public int getBrightnessPercent() {
        return brightnessPercent;
    }

    @Override
    public String toString() {
        return String.format("Display[%.1f\", bright=%d%%]", diagonalInches, brightnessPercent);
    }
}

class SmartDevice {
    private final Battery battery;
    private final Display display;
    private boolean poweredOn;

    public SmartDevice(int capacityMah, int chargePercent, double diagonalInches, int brightnessPercent) {
        this.battery = new Battery(capacityMah, chargePercent);
        this.display = new Display(diagonalInches, brightnessPercent);
        this.poweredOn = battery.getChargePercent() > 0;
    }

    public void watchVideo(int minutes) {
        if (!poweredOn || minutes <= 0) return;
        int intervals = minutes / 10;
        int lossPerInterval = (display.getBrightnessPercent() > 70) ? 2 : 1;
        battery.drain(intervals * lossPerInterval);
        if (battery.getChargePercent() == 0) {
            poweredOn = false;
        }
    }

    @Override
    public String toString() {
        return String.format("SmartDevice[on=%s, %s, %s]", poweredOn, battery, display);
    }
}

// 12
class LineSegment {
    private final Point2D start;
    private final Point2D end;

    public LineSegment(Point2D start, Point2D end) {
        this.start = (start != null) ? new Point2D(start.getX(), start.getY()) : new Point2D(0, 0);
        this.end = (end != null) ? new Point2D(end.getX(), end.getY()) : new Point2D(0, 0);
    }

    public double getLength() {
        return start.distanceTo(end);
    }

    public Point2D getMidpoint() {
        return new Point2D((start.getX() + end.getX()) / 2.0, (start.getY() + end.getY()) / 2.0);
    }

    @Override
    public String toString() {
        return String.format("Segment[%s -> %s]", start, end);
    }
}

// 13
class BankAccount {
    private final String iban;
    private double balance;

    public BankAccount(String iban, double balance) {
        this.iban = iban;
        this.balance = Math.max(0.0, balance);
    }

    public void deposit(double amount) {
        if (amount > 0.0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0.0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Account[%s, balance=%.2f]", iban, balance);
    }
}

class PlasticCard {
    private final String cardNumber;
    private final String expiryDate;
    private boolean blocked;
    private final BankAccount linkedAccount;

    public PlasticCard(String cardNumber, String expiryDate, BankAccount linkedAccount) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.linkedAccount = linkedAccount;
        this.blocked = false;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public boolean payAtTerminal(double amount) {
        if (blocked || linkedAccount == null) {
            return false;
        }
        return linkedAccount.withdraw(amount);
    }
}

// 14
class WeaponItem {
    private final String name;
    private final int bonusDamage;
    private int durability;

    public WeaponItem(String name, int bonusDamage, int durability) {
        this.name = name;
        this.bonusDamage = Math.max(0, bonusDamage);
        this.durability = Math.max(0, Math.min(100, durability));
    }

    public int useWeapon() {
        if (durability <= 0) {
            return 0;
        }
        durability = Math.max(0, durability - 10);
        return bonusDamage;
    }
}

class HeroCharacter {
    private final String nickname;
    private int baseStrength;
    private WeaponItem equippedWeapon;

    public HeroCharacter(String nickname, int baseStrength) {
        this.nickname = nickname;
        this.baseStrength = Math.max(1, baseStrength);
    }

    public void equip(WeaponItem newWeapon) {
        this.equippedWeapon = newWeapon;
    }

    public void unequip() {
        this.equippedWeapon = null;
    }

    public int attack() {
        int weaponBonus = (equippedWeapon != null) ? equippedWeapon.useWeapon() : 0;
        return baseStrength + weaponBonus;
    }
}

// 15
class DeliveryAddress {
    private String city;
    private String street;
    private int postOfficeNumber;

    public DeliveryAddress(String city, String street, int postOfficeNumber) {
        this.city = (city == null || city.isBlank()) ? "Unknown" : city;
        this.street = (street == null || street.isBlank()) ? "Unknown" : street;
        this.postOfficeNumber = Math.max(1, postOfficeNumber);
    }

    @Override
    public String toString() {
        return String.format("%s, %s, #%d", city, street, postOfficeNumber);
    }
}

class ParcelOrder {
    private final String orderId;
    private double weightKg;
    private DeliveryAddress destination;
    private boolean shipped;

    public ParcelOrder(String orderId, double weightKg, DeliveryAddress destination) {
        this.orderId = orderId;
        this.weightKg = Math.max(0.1, weightKg);
        this.destination = destination;
        this.shipped = false;
    }

    public void markAsShipped() {
        this.shipped = true;
    }

    public boolean changeDestination(DeliveryAddress newAddress) {
        if (shipped || newAddress == null) {
            return false;
        }
        this.destination = newAddress;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Order[%s, %.1fkg, shipped=%s, dest=%s]", orderId, weightKg, shipped, destination);
    }
}

// 16
class TemperatureSensor {
    private double currentTemp;

    public TemperatureSensor(double currentTemp) {
        this.currentTemp = currentTemp;
    }

    public void setCurrentTemp(double currentTemp) {
        this.currentTemp = currentTemp;
    }

    public double getCurrentTemp() {
        return currentTemp;
    }
}

class HeatingUnit {
    private boolean heatingOn;
    private final double powerKw;

    public HeatingUnit(double powerKw) {
        this.powerKw = Math.max(0.1, powerKw);
        this.heatingOn = false;
    }

    public void turnOn() {
        this.heatingOn = true;
    }

    public void turnOff() {
        this.heatingOn = false;
    }

    public boolean isHeatingOn() {
        return heatingOn;
    }

    @Override
    public String toString() {
        return String.format("Heater[%.1fkW, on=%s]", powerKw, heatingOn);
    }
}

class ClimateController {
    private final TemperatureSensor sensor;
    private final HeatingUnit heater;
    private double targetTemp;

    public ClimateController(TemperatureSensor sensor, HeatingUnit heater, double targetTemp) {
        this.sensor = sensor;
        this.heater = heater;
        this.targetTemp = targetTemp;
    }

    public void regulate() {
        double cur = sensor.getCurrentTemp();
        if (cur < targetTemp - 0.5) {
            heater.turnOn();
        } else if (cur >= targetTemp) {
            heater.turnOff();
        }
    }

    @Override
    public String toString() {
        return String.format("Climate[cur=%.1f, target=%.1f, %s]", sensor.getCurrentTemp(), targetTemp, heater);
    }
}

// 17
class Polyline {
    private final Point2D[] vertices;
    private int count;

    public Polyline(int capacity) {
        this.vertices = new Point2D[Math.max(2, capacity)];
        this.count = 0;
    }

    public void addVertex(double x, double y) {
        if (count < vertices.length) {
            vertices[count++] = new Point2D(x, y);
        }
    }

    public double getTotalLength() {
        double sum = 0.0;
        for (int i = 0; i < count - 1; i++) {
            sum += vertices[i].distanceTo(vertices[i + 1]);
        }
        return sum;
    }

    public double getClosedPerimeter() {
        if (count < 2) return 0.0;
        return getTotalLength() + vertices[count - 1].distanceTo(vertices[0]);
    }
}

// 18
class OrderItem {
    private final String productName;
    private final double unitPrice;
    private int quantity;

    public OrderItem(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        this.unitPrice = Math.max(0.0, unitPrice);
        this.quantity = Math.max(1, quantity);
    }

    public String getProductName() {
        return productName;
    }

    public void addQuantity(int delta) {
        if (delta > 0) {
            this.quantity += delta;
        }
    }

    public double getItemTotal() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-15s x%d @ %.2f = %.2f", productName, quantity, unitPrice, getItemTotal());
    }
}

class ShoppingOrder {
    private final OrderItem[] items;
    private int itemCount;

    public ShoppingOrder(int maxItems) {
        this.items = new OrderItem[Math.max(1, maxItems)];
        this.itemCount = 0;
    }

    public void addItem(String name, double price, int qty) {
        if (name == null || qty <= 0) return;
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getProductName().equalsIgnoreCase(name)) {
                items[i].addQuantity(qty);
                return;
            }
        }
        if (itemCount < items.length) {
            items[itemCount++] = new OrderItem(name, price, qty);
        }
    }

    public double calculateGrandTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].getItemTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("--- RECEIPT ---\n");
        for (int i = 0; i < itemCount; i++) {
            sb.append(items[i]).append("\n");
        }
        sb.append(String.format("TOTAL: %.2f", calculateGrandTotal()));
        return sb.toString();
    }
}

// 19
class BookItem {
    private final String title;
    private final String author;
    private final int pages;

    public BookItem(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = Math.max(1, pages);
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return String.format("'%s' (%s, %d p.)", title, author, pages);
    }
}

class Bookshelf {
    private final String genre;
    private final BookItem[] books;
    private int bookCount;

    public Bookshelf(String genre, int capacity) {
        this.genre = genre;
        this.books = new BookItem[Math.max(1, capacity)];
        this.bookCount = 0;
    }

    public boolean putBook(BookItem book) {
        if (book == null || bookCount >= books.length) {
            return false;
        }
        books[bookCount++] = book;
        return true;
    }

    public BookItem findLongestBook() {
        if (bookCount == 0) return null;
        BookItem longest = books[0];
        for (int i = 1; i < bookCount; i++) {
            if (books[i].getPages() > longest.getPages()) {
                longest = books[i];
            }
        }
        return longest;
    }

    public int getTotalPagesOnShelf() {
        int sum = 0;
        for (int i = 0; i < bookCount; i++) {
            sum += books[i].getPages();
        }
        return sum;
    }
}

// 20
class AudioTrack {
    private final String title;
    private final String artist;
    private final int durationSeconds;

    public AudioTrack(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public String formattedTime() {
        return String.format("%02d:%02d", durationSeconds / 60, durationSeconds % 60);
    }

    @Override
    public String toString() {
        return String.format("%s - %s [%s]", artist, title, formattedTime());
    }
}

class Playlist {
    private String name;
    private final AudioTrack[] tracks;
    private int trackCount;

    public Playlist(String name, int capacity) {
        this.name = name;
        this.tracks = new AudioTrack[Math.max(1, capacity)];
        this.trackCount = 0;
    }

    public void addTrack(AudioTrack track) {
        if (track != null && trackCount < tracks.length) {
            tracks[trackCount++] = track;
        }
    }

    public int getTotalDurationSeconds() {
        int sum = 0;
        for (int i = 0; i < trackCount; i++) {
            sum += tracks[i].getDurationSeconds();
        }
        return sum;
    }

    @Override
    public String toString() {
        int total = getTotalDurationSeconds();
        StringBuilder sb = new StringBuilder("Playlist: " + name + "\n");
        for (int i = 0; i < trackCount; i++) {
            sb.append("  ").append(tracks[i]).append("\n");
        }
        sb.append(String.format("Duration: %d хв %d сек", total / 60, total % 60));
        return sb.toString();
    }
}

// 21
class ServerNode {
    private final String ipAddress;
    private final int totalRamGb;
    private int usedRamGb;
    private boolean online;

    public ServerNode(String ipAddress, int totalRamGb, int usedRamGb, boolean online) {
        this.ipAddress = ipAddress;
        this.totalRamGb = Math.max(1, totalRamGb);
        this.usedRamGb = Math.max(0, Math.min(this.totalRamGb, usedRamGb));
        this.online = online;
    }

    public boolean isOnline() {
        return online;
    }

    public int getFreeRamGb() {
        return totalRamGb - usedRamGb;
    }

    public boolean allocateRam(int gb) {
        if (!online || gb <= 0 || getFreeRamGb() < gb) {
            return false;
        }
        usedRamGb += gb;
        return true;
    }
}

class DataCenterCluster {
    private final String clusterLocation;
    private final ServerNode[] nodes;
    private int nodeCount;

    public DataCenterCluster(String clusterLocation, int capacity) {
        this.clusterLocation = clusterLocation;
        this.nodes = new ServerNode[Math.max(1, capacity)];
        this.nodeCount = 0;
    }

    public void addNode(ServerNode node) {
        if (node != null && nodeCount < nodes.length) {
            nodes[nodeCount++] = node;
        }
    }

    public boolean deployContainer(int requiredRamGb) {
        for (int i = 0; i < nodeCount; i++) {
            if (nodes[i].isOnline() && nodes[i].allocateRam(requiredRamGb)) {
                return true;
            }
        }
        return false;
    }
}

// 22
class CourseModule {
    private final String topic;
    private final int lectureHours;
    private final int practiceHours;
    private final double maxScore;

    public CourseModule(String topic, int lectureHours, int practiceHours, double maxScore) {
        this.topic = topic;
        this.lectureHours = Math.max(0, lectureHours);
        this.practiceHours = Math.max(0, practiceHours);
        this.maxScore = Math.max(0.0, maxScore);
    }

    public int getTotalHours() {
        return lectureHours + practiceHours;
    }

    public double getMaxScore() {
        return maxScore;
    }
}

class UniversityCourse {
    private final String courseTitle;
    private final CourseModule[] modules;
    private int moduleCount;

    public UniversityCourse(String courseTitle, int capacity) {
        this.courseTitle = courseTitle;
        this.modules = new CourseModule[Math.max(1, capacity)];
        this.moduleCount = 0;
    }

    public void addModule(CourseModule m) {
        if (m != null && moduleCount < modules.length) {
            modules[moduleCount++] = m;
        }
    }

    public double getTotalEcts() {
        int hours = 0;
        for (int i = 0; i < moduleCount; i++) {
            hours += modules[i].getTotalHours();
        }
        return hours / 30.0;
    }

    public boolean isMaxScoreSum100() {
        double sum = 0.0;
        for (int i = 0; i < moduleCount; i++) {
            sum += modules[i].getMaxScore();
        }
        return Math.abs(sum - 100.0) < 1e-6;
    }
}

// 23
class TrainCarriage {
    private final int carriageNumber;
    private final String type;
    private final int totalSeats;
    private int occupiedSeats;

    public TrainCarriage(int carriageNumber, String type, int totalSeats, int occupiedSeats) {
        this.carriageNumber = carriageNumber;
        this.type = type;
        this.totalSeats = Math.max(1, totalSeats);
        this.occupiedSeats = Math.max(0, Math.min(this.totalSeats, occupiedSeats));
    }

    public int getCarriageNumber() {
        return carriageNumber;
    }

    public int getFreeSeats() {
        return totalSeats - occupiedSeats;
    }

    public boolean bookSeats(int count) {
        if (count <= 0 || getFreeSeats() < count) {
            return false;
        }
        occupiedSeats += count;
        return true;
    }
}

class PassengerTrain {
    private final String route;
    private final TrainCarriage[] carriages;
    private int carriageCount;

    public PassengerTrain(String route, int capacity) {
        this.route = route;
        this.carriages = new TrainCarriage[Math.max(1, capacity)];
        this.carriageCount = 0;
    }

    public void attachCarriage(TrainCarriage c) {
        if (c != null && carriageCount < carriages.length) {
            carriages[carriageCount++] = c;
        }
    }

    public int getTotalFreeSeats() {
        int sum = 0;
        for (int i = 0; i < carriageCount; i++) {
            sum += carriages[i].getFreeSeats();
        }
        return sum;
    }

    public boolean bookTicketsInCarriage(int carriageNumber, int seatsToBook) {
        for (int i = 0; i < carriageCount; i++) {
            if (carriages[i].getCarriageNumber() == carriageNumber) {
                return carriages[i].bookSeats(seatsToBook);
            }
        }
        return false;
    }
}

// 24
class LinearEquation {
    private final double a;
    private final double b;
    private final double c;

    public LinearEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean isSatisfiedBy(double x, double y) {
        return Math.abs((a * x + b * y) - c) < 1e-6;
    }
}

class EquationSystem {
    private final LinearEquation[] equations;
    private int count;

    public EquationSystem(int capacity) {
        this.equations = new LinearEquation[Math.max(1, capacity)];
        this.count = 0;
    }

    public void addEquation(LinearEquation eq) {
        if (eq != null && count < equations.length) {
            equations[count++] = eq;
        }
    }

    public boolean checkSolution(double x, double y) {
        for (int i = 0; i < count; i++) {
            if (!equations[i].isSatisfiedBy(x, y)) {
                return false;
            }
        }
        return true;
    }
}

// 25, 35
abstract class AbstractShape {
    private final String color;

    public AbstractShape(String color) {
        this.color = (color == null || color.isBlank()) ? "Білий" : color;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString() {
        return String.format("%s[color=%s, S=%.2f, P=%.2f]", getClass().getSimpleName(), color, getArea(), getPerimeter());
    }
}

class CircleShape extends AbstractShape {
    private final double radius;

    public CircleShape(String color, double radius) {
        super(color);
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class RectangleShape extends AbstractShape {
    private final double width;
    private final double height;

    public RectangleShape(String color, double width, double height) {
        super(color);
        this.width = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}

// 26
abstract class AbstractPowerPlant {
    private final String stationName;
    protected double baseCapacityMw;

    public AbstractPowerPlant(String stationName, double baseCapacityMw) {
        this.stationName = stationName;
        this.baseCapacityMw = Math.max(0.0, baseCapacityMw);
    }

    public abstract double generateMegawatts();

    public double calculateDailyProfit(double tariffPerMwh) {
        return generateMegawatts() * 24.0 * tariffPerMwh;
    }
}

class SolarPowerPlant extends AbstractPowerPlant {
    private double sunIntensityFactor;

    public SolarPowerPlant(String stationName, double baseCapacityMw, double sunIntensityFactor) {
        super(stationName, baseCapacityMw);
        this.sunIntensityFactor = Math.max(0.0, Math.min(1.0, sunIntensityFactor));
    }

    @Override
    public double generateMegawatts() {
        return baseCapacityMw * sunIntensityFactor;
    }
}

class WindPowerPlant extends AbstractPowerPlant {
    private double windSpeedMs;

    public WindPowerPlant(String stationName, double baseCapacityMw, double windSpeedMs) {
        super(stationName, baseCapacityMw);
        this.windSpeedMs = windSpeedMs;
    }

    @Override
    public double generateMegawatts() {
        if (windSpeedMs < 3.0 || windSpeedMs > 25.0) {
            return 0.0;
        }
        return baseCapacityMw * (windSpeedMs / 15.0);
    }
}

// 27
abstract class AbstractEmployee {
    private final int id;
    private final String name;
    protected double taxRate;

    public AbstractEmployee(int id, String name, double taxRate) {
        this.id = id;
        this.name = name;
        this.taxRate = Math.max(0.0, Math.min(0.9, taxRate));
    }

    public abstract double calculateGrossSalary();

    public final double calculateNetSalary() {
        return calculateGrossSalary() * (1.0 - taxRate);
    }
}

class SalariedEmployee extends AbstractEmployee {
    private final double monthlySalary;
    private final double bonus;

    public SalariedEmployee(int id, String name, double monthlySalary, double bonus) {
        super(id, name, 0.195);
        this.monthlySalary = Math.max(0.0, monthlySalary);
        this.bonus = Math.max(0.0, bonus);
    }

    @Override
    public double calculateGrossSalary() {
        return monthlySalary + bonus;
    }
}

class HourlyContractor extends AbstractEmployee {
    private final int hoursWorked;
    private final double hourlyRate;

    public HourlyContractor(int id, String name, int hoursWorked, double hourlyRate) {
        super(id, name, 0.195);
        this.hoursWorked = Math.max(0, hoursWorked);
        this.hourlyRate = Math.max(0.0, hourlyRate);
    }

    @Override
    public double calculateGrossSalary() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        int overtime = hoursWorked - 160;
        return 160 * hourlyRate + overtime * hourlyRate * 1.5;
    }
}

// 28
abstract class AbstractSequence {
    private final String title;

    public AbstractSequence(String title) {
        this.title = title;
    }

    public abstract double getTerm(int index);

    public double sumFirstN(int n) {
        double sum = 0.0;
        for (int i = 1; i <= n; i++) {
            sum += getTerm(i);
        }
        return sum;
    }
}

class HarmonicSequence extends AbstractSequence {
    public HarmonicSequence(String title) {
        super(title);
    }

    @Override
    public double getTerm(int index) {
        return 1.0 / index;
    }
}

class SquareNumbersSequence extends AbstractSequence {
    public SquareNumbersSequence(String title) {
        super(title);
    }

    @Override
    public double getTerm(int index) {
        return (double) index * index;
    }
}

// 29
abstract class AbstractTransaction {
    private final String txId;
    protected final double amount;

    public AbstractTransaction(String txId, double amount) {
        this.txId = txId;
        this.amount = Math.max(0.0, amount);
    }

    public abstract double calculateCommission();

    public final double getTotalDebit() {
        return amount + calculateCommission();
    }
}

class DomesticTransfer extends AbstractTransaction {
    public DomesticTransfer(String txId, double amount) {
        super(txId, amount);
    }

    @Override
    public double calculateCommission() {
        return Math.max(5.0, amount * 0.005);
    }
}

class CryptoTransfer extends AbstractTransaction {
    private final double networkGasFee;

    public CryptoTransfer(String txId, double amount, double networkGasFee) {
        super(txId, amount);
        this.networkGasFee = Math.max(0.0, networkGasFee);
    }

    @Override
    public double calculateCommission() {
        return networkGasFee;
    }
}

// 30
abstract class Solid3D {
    private final String materialName;
    private final double densityKgPerM3;

    public Solid3D(String materialName, double densityKgPerM3) {
        this.materialName = materialName;
        this.densityKgPerM3 = Math.max(0.0, densityKgPerM3);
    }

    public abstract double getVolume();

    public abstract double getSurfaceArea();

    public final double getMassKg() {
        return densityKgPerM3 * getVolume();
    }
}

class Sphere3D extends Solid3D {
    private final double radius;

    public Sphere3D(String materialName, double densityKgPerM3, double radius) {
        super(materialName, densityKgPerM3);
        this.radius = Math.max(0.0, radius);
    }

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    @Override
    public double getSurfaceArea() {
        return 4.0 * Math.PI * radius * radius;
    }
}

class Cylinder3D extends Solid3D {
    private final double radius;
    private final double height;

    public Cylinder3D(String materialName, double densityKgPerM3, double radius, double height) {
        super(materialName, densityKgPerM3);
        this.radius = Math.max(0.0, radius);
        this.height = Math.max(0.0, height);
    }

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public double getSurfaceArea() {
        return 2.0 * Math.PI * radius * (radius + height);
    }
}

// 31, 38
abstract class AbstractSensor {
    private final String location;
    private final double minSafe;
    private final double maxSafe;

    public AbstractSensor(String location, double minSafe, double maxSafe) {
        this.location = location;
        this.minSafe = minSafe;
        this.maxSafe = maxSafe;
    }

    public String getLocation() {
        return location;
    }

    public abstract double readValue();

    public abstract String getUnit();

    public final boolean isAlarmTriggered() {
        double val = readValue();
        return val < minSafe || val > maxSafe;
    }
}

class PressureSensor extends AbstractSensor {
    private double rawPressure;
    private final double calibrationFactor;

    public PressureSensor(String location, double minSafe, double maxSafe, double calibrationFactor) {
        super(location, minSafe, maxSafe);
        this.calibrationFactor = calibrationFactor;
    }

    public void setRawPressure(double rawPressure) {
        this.rawPressure = rawPressure;
    }

    @Override
    public double readValue() {
        return rawPressure * calibrationFactor;
    }

    @Override
    public String getUnit() {
        return "bar";
    }
}

class RadiationSensor extends AbstractSensor {
    private double doseRate;

    public RadiationSensor(String location, double minSafe, double maxSafe) {
        super(location, minSafe, maxSafe);
    }

    public void setDoseRate(double doseRate) {
        this.doseRate = doseRate;
    }

    @Override
    public double readValue() {
        return doseRate;
    }

    @Override
    public String getUnit() {
        return "μSv/h";
    }
}

// 32
abstract class AbstractCompressor {
    private final String algorithmName;

    public AbstractCompressor(String algorithmName) {
        this.algorithmName = algorithmName;
    }

    public abstract int estimateCompressedSize(int originalSizeBytes);

    public double getCompressionRatio(int originalSizeBytes) {
        if (originalSizeBytes <= 0) return 0.0;
        int comp = estimateCompressedSize(originalSizeBytes);
        return (1.0 - (double) comp / originalSizeBytes) * 100.0;
    }
}

class ZipCompressor extends AbstractCompressor {
    public ZipCompressor() {
        super("ZIP");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) Math.round(originalSizeBytes * 0.55);
    }
}

class UltraLzmaCompressor extends AbstractCompressor {
    public UltraLzmaCompressor() {
        super("LZMA");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        return (int) Math.round(originalSizeBytes * 0.30) + 128;
    }
}

// 33
abstract class AbstractPcPart {
    private final String model;
    private final double priceUah;

    public AbstractPcPart(String model, double priceUah) {
        this.model = model;
        this.priceUah = Math.max(0.0, priceUah);
    }

    public abstract int getPowerConsumptionWatts();
}

class ProcessorPart extends AbstractPcPart {
    private final int cores;
    private final int watts;

    public ProcessorPart(String model, double priceUah, int cores, int watts) {
        super(model, priceUah);
        this.cores = cores;
        this.watts = Math.max(0, watts);
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }
}

class VideoCardPart extends AbstractPcPart {
    private final int vramGb;
    private final int watts;

    public VideoCardPart(String model, double priceUah, int vramGb, int watts) {
        super(model, priceUah);
        this.vramGb = vramGb;
        this.watts = Math.max(0, watts);
    }

    @Override
    public int getPowerConsumptionWatts() {
        return watts;
    }
}

class DesktopPC {
    private final String name;
    private final int psuMaxWatts;
    private final AbstractPcPart[] parts;
    private int count;

    public DesktopPC(String name, int psuMaxWatts, int maxParts) {
        this.name = name;
        this.psuMaxWatts = Math.max(100, psuMaxWatts);
        this.parts = new AbstractPcPart[Math.max(1, maxParts)];
        this.count = 0;
    }

    public void addPart(AbstractPcPart part) {
        if (part != null && count < parts.length) {
            parts[count++] = part;
        }
    }

    public boolean isPsuStableWithMargin() {
        int totalWatts = 0;
        for (int i = 0; i < count; i++) {
            totalWatts += parts[i].getPowerConsumptionWatts();
        }
        return totalWatts * 1.2 <= psuMaxWatts;
    }
}

// 34
abstract class AbstractThruster {
    private final String thrusterId;

    public AbstractThruster(String thrusterId) {
        this.thrusterId = thrusterId;
    }

    public abstract double getThrustKn();

    public abstract double getFuelBurnRate();
}

class ChemicalThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public ChemicalThruster(String thrusterId, double thrustKn, double burnRate) {
        super(thrusterId);
        this.thrustKn = thrustKn;
        this.burnRate = burnRate;
    }

    @Override
    public double getThrustKn() {
        return thrustKn;
    }

    @Override
    public double getFuelBurnRate() {
        return burnRate;
    }
}

class IonThruster extends AbstractThruster {
    private final double thrustKn;
    private final double burnRate;

    public IonThruster(String thrusterId, double thrustKn, double burnRate) {
        super(thrusterId);
        this.thrustKn = thrustKn;
        this.burnRate = burnRate;
    }

    @Override
    public double getThrustKn() {
        return thrustKn;
    }

    @Override
    public double getFuelBurnRate() {
        return burnRate;
    }
}

class Spacecraft {
    private final String shipName;
    private final double dryMassTons;
    private final AbstractThruster[] thrusters;
    private int count;

    public Spacecraft(String shipName, double dryMassTons, int capacity) {
        this.shipName = shipName;
        this.dryMassTons = Math.max(0.1, dryMassTons);
        this.thrusters = new AbstractThruster[Math.max(1, capacity)];
        this.count = 0;
    }

    public void addThruster(AbstractThruster t) {
        if (t != null && count < thrusters.length) {
            thrusters[count++] = t;
        }
    }

    public double getTotalThrustKn() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += thrusters[i].getThrustKn();
        }
        return sum;
    }

    public double getInitialAcceleration() {
        // 1 kN = 1000 N; 1 ton = 1000 kg -> kN / tons = m/s^2
        return getTotalThrustKn() / dryMassTons;
    }
}

// 35
class LandPlot {
    private final double totalPlotAreaM2;
    private final AbstractShape[] structures;
    private int count;

    public LandPlot(double totalPlotAreaM2, int capacity) {
        this.totalPlotAreaM2 = Math.max(1.0, totalPlotAreaM2);
        this.structures = new AbstractShape[Math.max(1, capacity)];
        this.count = 0;
    }

    private double getOccupiedArea() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += structures[i].getArea();
        }
        return sum;
    }

    public boolean addStructure(AbstractShape s) {
        if (s == null || count >= structures.length) {
            return false;
        }
        if (getOccupiedArea() + s.getArea() > totalPlotAreaM2 * 0.6) {
            return false;
        }
        structures[count++] = s;
        return true;
    }

    public double getFreeGreenArea() {
        return Math.max(0.0, totalPlotAreaM2 - getOccupiedArea());
    }
}

// 36
abstract class AbstractAsset {
    private final String ticker;
    protected double investedAmount;

    public AbstractAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = Math.max(0.0, investedAmount);
    }

    public double getInvestedAmount() {
        return investedAmount;
    }

    public abstract double calculateAnnualReturn();
}

class GovernmentBond extends AbstractAsset {
    private final double couponRate;

    public GovernmentBond(String ticker, double investedAmount, double couponRate) {
        super(ticker, investedAmount);
        this.couponRate = couponRate;
    }

    @Override
    public double calculateAnnualReturn() {
        return investedAmount * couponRate;
    }
}

class DividendStock extends AbstractAsset {
    private final double growthRate;
    private final double dividendYield;
    private final double taxRate;

    public DividendStock(String ticker, double investedAmount, double growthRate, double dividendYield, double taxRate) {
        super(ticker, investedAmount);
        this.growthRate = growthRate;
        this.dividendYield = dividendYield;
        this.taxRate = taxRate;
    }

    @Override
    public double calculateAnnualReturn() {
        double gross = investedAmount * (growthRate + dividendYield);
        return gross * (1.0 - taxRate);
    }
}

class InvestmentPortfolio {
    private final String investorName;
    private final AbstractAsset[] assets;
    private int count;

    public InvestmentPortfolio(String investorName, int capacity) {
        this.investorName = investorName;
        this.assets = new AbstractAsset[Math.max(1, capacity)];
        this.count = 0;
    }

    public void addAsset(AbstractAsset asset) {
        if (asset != null && count < assets.length) {
            assets[count++] = asset;
        }
    }

    public double getTotalInvested() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += assets[i].getInvestedAmount();
        }
        return sum;
    }

    public double getTotalAnnualReturn() {
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += assets[i].calculateAnnualReturn();
        }
        return sum;
    }
}

// 37
abstract class AbstractHeroUnit {
    private final String name;
    protected int hp;

    public AbstractHeroUnit(String name, int hp) {
        this.name = name;
        this.hp = Math.max(0, hp);
    }

    public abstract int getCombatPower();

    public abstract String getRole();
}

class TankWarrior extends AbstractHeroUnit {
    private final int armor;

    public TankWarrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = Math.max(0, armor);
    }

    @Override
    public int getCombatPower() {
        return hp / 2 + armor * 3;
    }

    @Override
    public String getRole() {
        return "Tank";
    }
}

class ArcaneMage extends AbstractHeroUnit {
    private final int spellPower;

    public ArcaneMage(String name, int hp, int spellPower) {
        super(name, hp);
        this.spellPower = Math.max(0, spellPower);
    }

    @Override
    public int getCombatPower() {
        return spellPower * 4 + hp / 5;
    }

    @Override
    public String getRole() {
        return "DPS";
    }
}

class RaidParty {
    private final String guildName;
    private final AbstractHeroUnit[] members;
    private int memberCount;

    public RaidParty(String guildName, int capacity) {
        this.guildName = guildName;
        this.members = new AbstractHeroUnit[Math.max(1, capacity)];
        this.memberCount = 0;
    }

    public void addMember(AbstractHeroUnit unit) {
        if (unit != null && memberCount < members.length) {
            members[memberCount++] = unit;
        }
    }

    public boolean isReadyForRaid(int dungeonDifficulty) {
        boolean hasTank = false;
        int totalPower = 0;
        for (int i = 0; i < memberCount; i++) {
            if ("Tank".equals(members[i].getRole())) {
                hasTank = true;
            }
            totalPower += members[i].getCombatPower();
        }
        return hasTank && totalPower > dungeonDifficulty;
    }
}

// 38
class EmergencySiren {
    private boolean sounding;

    public void activate() {
        this.sounding = true;
    }

    public boolean isSounding() {
        return sounding;
    }
}

class SmartLab {
    private final String labName;
    private final EmergencySiren siren;
    private final AbstractSensor[] sensors;
    private int count;

    public SmartLab(String labName, int capacity) {
        this.labName = labName;
        this.siren = new EmergencySiren();
        this.sensors = new AbstractSensor[Math.max(1, capacity)];
        this.count = 0;
    }

    public void addSensor(AbstractSensor s) {
        if (s != null && count < sensors.length) {
            sensors[count++] = s;
        }
    }

    public void runDiagnostics() {
        boolean anyAlarm = false;
        for (int i = 0; i < count; i++) {
            boolean alarm = sensors[i].isAlarmTriggered();
            System.out.println(labName + " [" + sensors[i].getLocation() + "] = " + sensors[i].readValue() + " " + sensors[i].getUnit() + " | alarm=" + alarm);
            if (alarm) {
                anyAlarm = true;
            }
        }
        if (anyAlarm) {
            siren.activate();
            System.out.println("Siren activated: " + siren.isSounding());
        }
    }
}

// 39
abstract class AbstractFilter {
    private final String filterName;

    public AbstractFilter(String filterName) {
        this.filterName = filterName;
    }

    public abstract double processSample(double x);
}

class AmplifierFilter extends AbstractFilter {
    private final double gain;

    public AmplifierFilter(double gain) {
        super("Amplifier");
        this.gain = gain;
    }

    @Override
    public double processSample(double x) {
        return x * gain;
    }
}

class ClippingFilter extends AbstractFilter {
    private final double threshold;

    public ClippingFilter(double threshold) {
        super("Clipper");
        this.threshold = Math.abs(threshold);
    }

    @Override
    public double processSample(double x) {
        return Math.max(-threshold, Math.min(threshold, x));
    }
}

class SignalProcessor {
    private final AbstractFilter[] pipeline;
    private int filterCount;

    public SignalProcessor(int capacity) {
        this.pipeline = new AbstractFilter[Math.max(1, capacity)];
        this.filterCount = 0;
    }

    public void addFilter(AbstractFilter filter) {
        if (filter != null && filterCount < pipeline.length) {
            pipeline[filterCount++] = filter;
        }
    }

    public double[] process(double[] signal) {
        if (signal == null) return new double[0];
        double[] out = Arrays.copyOf(signal, signal.length);
        for (int f = 0; f < filterCount; f++) {
            for (int i = 0; i < out.length; i++) {
                out[i] = pipeline[f].processSample(out[i]);
            }
        }
        return out;
    }
}