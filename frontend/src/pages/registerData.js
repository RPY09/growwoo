export const COUNTRY_CONFIG = {
  IN: {
    code: 'IN',
    name: 'India',
    phoneCode: '+91',
    dateFormat: 'DD/MM/YY',
    datePlaceholder: 'DD/MM/YY',
    currency: 'INR',
    currencySymbol: '₹',
    salaryPlaceholder: 'e.g. 6,00,000 / year',
  },
  US: {
    code: 'US',
    name: 'United States',
    phoneCode: '+1',
    dateFormat: 'MM/DD/YY',
    datePlaceholder: 'MM/DD/YY',
    currency: 'USD',
    currencySymbol: '$',
    salaryPlaceholder: 'e.g. 75,000 / year',
  },
}

export const EXPERIENCE_MODES = [
  {
    id: 'fulltime',
    title: 'I have full-time work experience.',
    desc: 'Full-time roles in any organization.',
  },
  {
    id: 'internship',
    title: 'I have internship experience.',
    desc: 'Academic, summer, or industrial internships.',
  },
  {
    id: 'both',
    title: 'I have both internship and full time.',
    desc: 'Combined internship and full-time history.',
  },
  {
    id: 'none',
    title: 'I have no professional experience yet.',
    desc: 'Skip this section and move directly to projects.',
  },
]

export const PROJECT_TYPES = [
  'Academic',
  'Personal',
  'Internship',
  'Hackathon',
  'Open source',
]

export const SKILL_CATEGORIES = [
  { id: 'programming', label: 'Programming languages', examples: 'Java, Python, JavaScript, C++' },
  { id: 'frameworks', label: 'Frameworks', examples: 'Spring Boot, React, Django' },
  { id: 'databases', label: 'Databases', examples: 'MySQL, PostgreSQL, MongoDB' },
  { id: 'cloud', label: 'Cloud', examples: 'AWS, Azure, GCP' },
  { id: 'tools', label: 'Tools', examples: 'Git, GitHub, Docker, Postman' },
  { id: 'dataTools', label: 'Data tools', examples: 'Excel, Power BI, Tableau' },
  { id: 'other', label: 'Other skills', examples: 'Communication, problem-solving, documentation' },
]

export const PROFICIENCY_LEVELS = ['Beginner', 'Intermediate', 'Advanced']

export const SKILL_CONTEXTS = [
  'Education',
  'Project',
  'Internship',
  'Employment',
  'Certification',
]

export const SKILL_RECENCY = [
  'Currently using',
  'Within last 6 months',
  '6–12 months ago',
  'Over 1 year ago',
]

export const WORK_ARRANGEMENTS = ['Remote', 'Hybrid', 'On-site', 'No preference']

export const EMPLOYMENT_TYPES = ['Full-time', 'Internship', 'Contract', 'Apprenticeship']

export const START_AVAILABILITY = [
  'Immediately',
  'Within 15 days',
  'Within 30 days',
  'Within 60 days',
  'After graduation',
  'Select a date',
]

export const createEmptyEducation = () => ({
  qualification: '',
  specialization: '',
  institution: '',
  universityBoard: '',
  status: 'Graduated',
  startDate: '',
  completionDate: '',
  cgpa: '',
  institutionAddress: '',
})

export const createEmptyExperience = () => ({
  company: '',
  jobTitle: '',
  startDate: '',
  endDate: '',
  currentlyWorking: false,
  rolePurpose: '',
  tasks: ['', ''],
  technologiesUsed: '',
  implementation: '',
  individualContribution: '',
  resultOutcome: '',
})

export const createEmptyProject = () => ({
  title: '',
  type: 'Academic',
  description: '',
  languages: '',
  frameworks: '',
  databases: '',
  toolsLibraries: '',
  features: [''],
  individualContribution: '',
  apisIntegrations: '',
  githubUrl: '',
  liveDemoUrl: '',
  docsOrVideoUrl: '',
})

export const createEmptySkill = (category = 'programming') => ({
  category,
  name: '',
  proficiency: 'Intermediate',
  whereUsed: 'Project',
  recency: 'Currently using',
  supportingRef: '',
})

export const createEmptyCertification = () => ({
  name: '',
  issuer: '',
  issueDate: '',
  credentialUrl: '',
})

export function getActiveSteps(countryCode) {
  const steps = [
    { id: 'basic', label: 'Basic Info' },
  ]
  if (countryCode === 'US') {
    steps.push({ id: 'address', label: 'Address' })
  }
  steps.push(
    { id: 'education', label: 'Education' },
    { id: 'experience', label: 'Experience' },
    { id: 'projects', label: 'Projects' },
    { id: 'skills', label: 'Skills' },
  )
  if (countryCode === 'US') {
    steps.push({ id: 'workAuth', label: 'Work Auth' })
  }
  steps.push(
    { id: 'preferences', label: 'Preferences' },
    { id: 'certifications', label: 'Resume & Certs' },
  )
  return steps
}
