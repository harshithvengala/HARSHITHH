export interface ProjectConfig {
  masonWage: number;
  laborWage: number;
  electricianWage: number;
  plumberWage: number;
  cementRate: number;
  steelRate: number;
  sandRate: number;
  aggregateRate: number;
  brickRate: number;
}

export interface ProjectInputs {
  builtUpArea: number;
  numberOfFloors: number;
  projectTimeline: number;
}

export const DEFAULT_CONFIG: ProjectConfig = {
  masonWage: 800,
  laborWage: 600,
  electricianWage: 1000,
  plumberWage: 1000,
  cementRate: 400,
  steelRate: 60,
  sandRate: 1500,
  aggregateRate: 1800,
  brickRate: 6000,
};

export function calculateTimelineCompression(
  originalTimeline: number,
  newTimeline: number,
  originalCost: number,
  phases: any[]
): {
  newCost: number;
  costIncrease: number;
  percentageIncrease: number;
  workforceIncrease: number;
  risks: string[];
} {
  const compressionRatio = newTimeline / originalTimeline;

  const workforceMultiplier = 1 / compressionRatio;
  const efficiencyLoss = 1 - compressionRatio;
  const overtimeCost = originalCost * 0.3 * efficiencyLoss;
  const additionalWorkforceCost = originalCost * 0.4 * (workforceMultiplier - 1);

  const newCost = originalCost + overtimeCost + additionalWorkforceCost;
  const costIncrease = newCost - originalCost;
  const percentageIncrease = (costIncrease / originalCost) * 100;

  const risks: string[] = [];

  if (compressionRatio < 0.7) {
    risks.push('Severe timeline compression may compromise quality');
    risks.push('Worker fatigue and safety concerns');
    risks.push('Material procurement challenges');
  } else if (compressionRatio < 0.85) {
    risks.push('Moderate risk of quality issues');
    risks.push('Increased overtime requirements');
    risks.push('Coordination complexity increases');
  }

  if (workforceMultiplier > 1.5) {
    risks.push('Significant workforce increase required');
    risks.push('Site congestion and management challenges');
  }

  return {
    newCost,
    costIncrease,
    percentageIncrease,
    workforceIncrease: (workforceMultiplier - 1) * 100,
    risks,
  };
}
