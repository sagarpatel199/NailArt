export function getIsoRangeForNext30Days(): { from: string; to: string } {
  const now = new Date();

  const fromDate = new Date(Date.UTC(
    now.getFullYear(),
    now.getMonth(),
    now.getDate(),
    0, 0, 0, 0
  ));

  const toDate = new Date(fromDate);
  toDate.setDate(toDate.getDate() + 30);

  return {
    from: fromDate.toISOString(),
    to: toDate.toISOString(),
  };
}
