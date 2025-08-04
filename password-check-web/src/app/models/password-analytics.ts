export interface PasswordAnalytics {
  strengthDistribution: { [key: string]: number };
  lengthDistribution: { [key: number]: number };
  characterTypeDistribution: { [key: string]: number };
  averageEntropy: number;
  totalPasswordsChecked: number;
}
