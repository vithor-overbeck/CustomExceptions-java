
void main() throws ParseException{
    Scanner sc = new Scanner(System.in);
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    IO.print("Room number: ");
    int number = sc.nextInt();

    IO.print("Checkin date (dd/MM/yyyy): ");
    Date checkIn = sdf.parse(sc.next());

    IO.print("Checkin date (dd/MM/yyyy): ");
    Date checkOut = sdf.parse(sc.next());

    if (!checkOut.after(checkIn)){
        IO.print("Error in reservation : Check-out date must be after check-in date");
    }
    else {
        Reservation reservation = new Reservation(number, checkIn, checkOut);
        IO.print("Reservation: " + reservation);
        IO.println();

        IO.println("Enter date to  update the reservation: ");
        IO.print("Check-in date (dd/MM/yyyy): ");
        checkIn = sdf.parse(sc.next());
        IO.print("Check-out date (dd/MM/yyyy): ");
        checkOut = sdf.parse(sc.next());

        Date now = new Date();
            if (checkIn.before(now) || checkOut.before(now)){
                IO.println("Error in reservation : Reservation dates for update must be future dates");
            }
            else if (!checkOut.after(checkIn)){
                IO.println("Error in reservation: Check-out date must be after check-in date");
            }
            else{
                reservation.updateDates(checkIn, checkOut);
                IO.println("Reservation: " + reservation);
            }
    }

    sc.close();
}